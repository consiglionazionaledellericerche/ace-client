package it.cnr.si.repository.anagrafica;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import io.jsonwebtoken.*;
import it.cnr.si.service.AceURLCondition;
import it.cnr.si.service.AuthService;
import it.cnr.si.service.dto.anagrafica.AceJwt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Conditional;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Date;
import java.util.Optional;

@Component
@Conditional(AceURLCondition.class)
public class TokenRequestInterceptor implements RequestInterceptor {

    private static final int SEC = 1000;
    private final Logger log = LoggerFactory.getLogger(TokenRequestInterceptor.class);
    @Value("${ace.username}")
    private String username;
    @Value("${ace.password}")
    private String password;

    @Autowired
    private AuthService authService;
    private AceJwt token;
    private Date bestBefore;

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

        if (isExpiringOrExpired(bestBefore)) {
            // se è scaduto anche il refresh token devo rifare il login
            if (isExpiringOrExpired(token.getRefresh_token())) {
                login();
            } else {
                token = authService.getRefreshedToken(token.getRefresh_token());
                bestBefore = new Date(System.currentTimeMillis() + token.getExpires_in() * SEC);
            }
        }

        requestTemplate.header("Authorization", "Bearer " + token.getAccess_token());
    }

    private boolean isExpiringOrExpired(String jwtToken) {
        try {
            int i = jwtToken.lastIndexOf('.');
            String withoutSignature = jwtToken.substring(0, i + 1);
            Jwt<Header, Claims> untrusted = Jwts.parser().parseClaimsJwt(withoutSignature);
            return Optional.ofNullable(untrusted)
                    .flatMap(headerClaimsJwt -> Optional.ofNullable(headerClaimsJwt.getBody()))
                    .flatMap(claims -> Optional.ofNullable(claims.getExpiration()))
                    .map(date -> isExpiringOrExpired(date))
                    .orElse(Boolean.TRUE);
        } catch (ExpiredJwtException _ex) {
            log.trace("JWT Token {} is expired", jwtToken);
            return Boolean.TRUE;
        }

    }

    private boolean isExpiringOrExpired(Date bestBefore) {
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
