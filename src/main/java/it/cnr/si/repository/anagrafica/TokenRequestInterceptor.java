package it.cnr.si.repository.anagrafica;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import it.cnr.si.service.AuthService;
import it.cnr.si.service.dto.anagrafica.AceJwt;
import org.springframework.stereotype.Component;

@Component
public class TokenRequestInterceptor implements RequestInterceptor {

    private String token;

    public TokenRequestInterceptor(String token) {
        this.token = token;
    }

    @Override
    public void apply(RequestTemplate requestTemplate) {
        requestTemplate.header("Authorization", "Bearer " + token);
    }
}
