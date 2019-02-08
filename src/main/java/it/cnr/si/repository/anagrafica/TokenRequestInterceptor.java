package it.cnr.si.repository.anagrafica;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import it.cnr.si.service.dto.anagrafica.AceJwt;
import it.cnr.si.service.AuthService;

import java.util.Date;

public class TokenRequestInterceptor implements RequestInterceptor {

    private AuthService authService;
    private AceJwt token;
    private Date bestBefore;

    private static final int SEC = 1000;

    public TokenRequestInterceptor(AuthService authService, String username, String password) {
        this.authService = authService;
        token = authService.getToken(username, password);
        bestBefore = new Date(System.currentTimeMillis() + token.getExpires_in() * SEC);
    }

    @Override
    public void apply(RequestTemplate requestTemplate) {

        if(isExpired()) {
            token = authService.getRefreshedToken(token.getRefresh_token());
            bestBefore = new Date(System.currentTimeMillis() + token.getExpires_in() * SEC);
        }

        requestTemplate.header("Authorization", "Bearer " + token.getAccess_token());
    }

    private boolean isExpired() {
        return bestBefore.before(new Date());
    }

}
