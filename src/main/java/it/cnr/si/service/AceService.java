package it.cnr.si.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import feign.Feign;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.Ace;
import it.cnr.si.repository.anagrafica.TokenRequestInterceptor;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import net.dongliu.gson.GsonJava8TypeAdapterFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import org.springframework.web.context.WebApplicationContext;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Service
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class AceService {

    @Value("${ace.url}")
    private String baseUrl;
    private AuthService authService;
    private Gson gsonParser;
    private Ace ace;

    public AceService(AuthService authService) {
        this.authService = authService;
    }

    public void init() {

        DateTimeFormatter formatter = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:mm:ss.SSS", Locale.ITALIAN)
            .withZone(ZoneId.of("Europe/Rome"));

        GsonJava8TypeAdapterFactory typeAdapterFactory = new GsonJava8TypeAdapterFactory()
            .setInstantFormatter(formatter);

        gsonParser = new GsonBuilder().registerTypeAdapterFactory(typeAdapterFactory).create();

        ace = Feign.builder()
            .requestInterceptor(new TokenRequestInterceptor(authService))
            .decoder(new GsonDecoder(gsonParser))
            .encoder(new GsonEncoder(gsonParser))
            .target(Ace.class, baseUrl);

    }

    private Ace getAce() {
        if(ace==null) {
            init();
        }
        return ace;
    }
    public PersonaWebDto getPersonaByUsername(String username) {
        return getAce().personaByUsername(username);
    }

}
