package it.cnr.si.repository.anagrafica;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import it.cnr.si.service.AuthService;
import org.springframework.stereotype.Component;

@Component
public class TokenRequestInterceptor implements RequestInterceptor {

    private AuthService authService;

    public TokenRequestInterceptor(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public void apply(RequestTemplate requestTemplate) {
        requestTemplate.header("Authorization", "Bearer " + authService.getAccessToken());
    }
}
