package it.cnr.si.service;

import feign.Feign;
import feign.auth.BasicAuthRequestInterceptor;
import feign.form.FormEncoder;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.AuthJWT;
import it.cnr.si.service.dto.anagrafica.AceJwt;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;

@Service
@ConditionalOnProperty(name = "ace.url")
public class AuthService {

    @Value("${ace.url}")
    private String baseUrl;
    @Value("${authJWT.username}")
    private String username;
    @Value("${authJWT.password}")
    private String password;

    private AuthJWT authJWT;

    @PostConstruct
    private void init() {
        authJWT = Feign.builder()
                .requestInterceptor(new BasicAuthRequestInterceptor(username, password))
                .decoder(new GsonDecoder())
                .encoder(new FormEncoder(new GsonEncoder()))
                .target(AuthJWT.class, baseUrl);
    }

    public AceJwt getToken(String username, String password) {
        return authJWT.getToken(username, password);
    }

    public String getAccessToken(String username, String password, boolean rememberMe) {
        return authJWT.getToken(username, password).getAccess_token();
    }

    public AceJwt getRefreshedToken(String refreshToken) {
        return authJWT.getRefreshedToken(refreshToken);
    }

}
