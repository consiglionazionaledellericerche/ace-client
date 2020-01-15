package it.cnr.si.repository.anagrafica;

import feign.RetryableException;
import feign.Retryer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "ace.url")
public class ReauthenticateRetryer extends Retryer.Default {

    @Autowired
    private TokenRequestInterceptor tokenRequestInterceptor;

    public ReauthenticateRetryer() {
        super();
    }

    public ReauthenticateRetryer(TokenRequestInterceptor tokenRequestInterceptor) {
        super();
        this.tokenRequestInterceptor = tokenRequestInterceptor;
    }

    @Override
    public void continueOrPropagate(RetryableException e) {
        if (e instanceof RetryableAuthenticationException)
            tokenRequestInterceptor.login();
        super.continueOrPropagate(e);
    }

    // Feign clona il retryer per ogni richiesta
    // ho bisogno di passarmi l'interceptor ai cloni manualmente
    @Override
    public Retryer clone() {
        return new ReauthenticateRetryer(tokenRequestInterceptor);
    }
}
