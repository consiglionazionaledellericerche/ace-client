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
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Date;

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
    private static final int DELTA = 1 * SEC; // grace period

    @PostConstruct
    public void init() {
        login();
    }

    private void login() {
        token = authService.getToken(username, password);
        bestBefore = new Date(System.currentTimeMillis() + token.getExpires_in() * SEC - DELTA);
    }

    @Override
    public void apply(RequestTemplate requestTemplate) {

        if(isExpiringOrExpired()) {
            try {
                token = authService.getRefreshedToken(token.getRefresh_token());
                bestBefore = new Date(System.currentTimeMillis() + token.getExpires_in() * SEC);
            } catch (FeignException e) {
                if (e.status() == HttpStatus.UNAUTHORIZED.value()) {
                    log.info("Token scaduto, riloggo con Ace");
                    login();
                } else {
                    log.error("Errore non gestibile con status {}, {}", e.status(), e);
                    throw e;
                }
            }
        }

        requestTemplate.header("Authorization", "Bearer " + token.getAccess_token());
    }

    private boolean isExpiringOrExpired() {
        Date fiveSecondsInTheFuture = new Date();
        fiveSecondsInTheFuture.setTime(fiveSecondsInTheFuture.getTime() + 5000);
        return bestBefore.before(fiveSecondsInTheFuture);

    }

}
