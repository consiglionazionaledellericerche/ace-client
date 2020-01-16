package it.cnr.si.repository.anagrafica;

import feign.FeignException;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import it.cnr.si.service.dto.anagrafica.AceJwt;
import it.cnr.si.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.*;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.net.URI;
import java.security.SecureRandom;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Component
@ConditionalOnProperty(name = "ace.url")
public class TokenRequestInterceptor implements RequestInterceptor {

    private final Logger log = LoggerFactory.getLogger(TokenRequestInterceptor.class);

    @Value("${ace.username}")
    private String username;
    @Value("${ace.password}")
    private String password;

    @Autowired
    private AuthService authService;
    private AceJwt token;
    private Date bestBefore;

    private static final int SEC = 1000;

    @PostConstruct
    public void init() {
        login();
    }

    // friendly per poter loggare da ReauthenticateRetryer
    void login() {
        token = authService.getToken(username, password);
        bestBefore = new Date(System.currentTimeMillis() + token.getExpires_in() * SEC);
    }

    @Override
    public void apply(RequestTemplate requestTemplate) {

        if(isExpiringOrExpired()) {
            token = authService.getRefreshedToken(token.getRefresh_token());
            bestBefore = new Date(System.currentTimeMillis() + token.getExpires_in() * SEC);
        }

        requestTemplate.header("Authorization", "Bearer " + token.getAccess_token());
    }

    private boolean isExpiringOrExpired() {
        Date fiveSecondsInTheFuture = new Date();
        fiveSecondsInTheFuture.setTime(fiveSecondsInTheFuture.getTime() + 5000);
        boolean before = bestBefore.before(fiveSecondsInTheFuture);
        log.trace("Current time {}, expiration time {}, 5secITF {}, before? {}",
                new Date(),
                bestBefore,
                fiveSecondsInTheFuture,
                before);
        return before;

    }

}
