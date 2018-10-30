package it.cnr.si.service;

import feign.Feign;
import feign.form.FormEncoder;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.AuthJWT;
import it.cnr.si.service.dto.anagrafica.AceJwt;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Date;

@Service
public class AuthService {

    @Value("${ace.url}")
    private String baseUrl;
    private AuthJWT authJWT;
    private AceJwt token;
    private Date bestbefore;

    private static final int SEC = 1000;

    @PostConstruct
    public void init() {
        authJWT = Feign.builder()
            .decoder(new GsonDecoder())
            .encoder(new FormEncoder(new GsonEncoder()))
            .target(AuthJWT.class, baseUrl);
    }

    public AceJwt getToken(String username, String password) {
        token = authJWT.getToken(username, password);
        bestbefore = new Date(System.currentTimeMillis() + token.getExpires_in() * SEC);
        return token;
    }

    public String getAccessToken() {
        if(isExpired()) {
            token = authJWT.getRefreshedToken(token.getRefresh_token());
        }
        return token.getAccess_token();
    }

    public String getAccessToken(String username, String password, boolean rememberMe) {
        return authJWT.getToken(username, password).getAccess_token();
    }

    public AceJwt getRefreshedToken(String refreshToken) {
        return authJWT.getRefreshedToken(refreshToken);
    }

    private boolean isExpired() {
        return bestbefore.before(new Date());
    }
}
