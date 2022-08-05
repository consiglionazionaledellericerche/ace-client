package it.cnr.si.repository.anagrafica;

import feign.RequestInterceptor;
import feign.RetryableException;
import feign.Retryer;
import it.cnr.si.service.AceURLCondition;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Conditional;
import org.springframework.stereotype.Component;

@Component
@Conditional(AceURLCondition.class)
public class ReauthenticateRetryer extends Retryer.Default {

    @Autowired @Qualifier("tokenRequestInterceptor")
    private RequestInterceptor tokenRequestInterceptor;

    @Override
    public void continueOrPropagate(RetryableException e) {
        if (e instanceof RetryableAuthenticationException){
            ((TokenRequestInterceptor)tokenRequestInterceptor).login();
        }
        super.continueOrPropagate(e);
    }

    // Feign clona il retryer per ogni richiesta
    // ho bisogno di passarmi l'interceptor ai cloni manualmente
    @Override
    public Retryer clone() {
        final ReauthenticateRetryer reauthenticateRetryer = new ReauthenticateRetryer();
        reauthenticateRetryer.tokenRequestInterceptor = this.tokenRequestInterceptor;
        return reauthenticateRetryer;
    }
}
