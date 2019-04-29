package it.cnr.si.service;

import feign.Feign;
import feign.auth.BasicAuthRequestInterceptor;
import feign.form.FormEncoder;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.Siper;
import it.cnr.si.service.dto.anagrafica.UserInfoDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;

/**
 * Chi utilizza questa classe deve necessariamente definire all'interno della propria applicazione
 * le seguenti properties
 *
 * siper.url, siper.username, siper.password
 *
 * Altrimenti l'avvio dell'applicazione fallisce con errore
 * No qualifying bean of type [it.cnr.si.service.SiperService] found for dependency [it.cnr.si.service.SiperService]
 *
 */
@Service
@ConditionalOnProperty(name = "siper.url")
public class SiperService {

    @Value("${siper.url}")
    private String baseUrl;
    @Value("${siper.username}")
    private String username;
    @Value("${siper.password}")
    private String password;

    private Siper siper;

    @PostConstruct
    private void init() {
        siper = Feign.builder()
                .requestInterceptor(new BasicAuthRequestInterceptor(username, password))
                .decoder(new GsonDecoder())
                .encoder(new FormEncoder(new GsonEncoder()))
                .target(Siper.class, baseUrl);
    }

    public UserInfoDto getUserInfo(String username) {
        return siper.getUserInfo(username);
    }

}
