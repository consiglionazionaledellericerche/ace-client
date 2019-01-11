package it.cnr.si.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import feign.Feign;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.Ace;
import it.cnr.si.repository.anagrafica.TokenRequestInterceptor;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.PersonaEntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.RuoloWebDto;
import net.dongliu.gson.GsonJava8TypeAdapterFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class AceService {

    @Value("${ace.url}")
    private String baseUrl;
    @Value("${ace.username}")
    private String username;
    @Value("${ace.password}")
    private String password;

    private AuthService authService;
    private Gson gsonParser;
    private Ace ace;

    public AceService(AuthService authService) {
        this.authService = authService;
    }

    @PostConstruct
    public void init() {

        DateTimeFormatter formatter = DateTimeFormatter
                .ofPattern("yyyy-MM-dd HH:mm:ss.SSS", Locale.ITALIAN)
                .withZone(ZoneId.of("Europe/Rome"));

        GsonJava8TypeAdapterFactory typeAdapterFactory = new GsonJava8TypeAdapterFactory()
                .setInstantFormatter(formatter);

        gsonParser = new GsonBuilder().registerTypeAdapterFactory(typeAdapterFactory).create();


        ace = Feign.builder()
                .requestInterceptor(new TokenRequestInterceptor(authService, username, password))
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

    public PersonaWebDto personaById(int id) {
        return getAce().personaById(id);
    }

    public PersonaWebDto personaByUsername(String username) {
        return getAce().personaByUsername(username);
    }

    public PageDto<PersonaWebDto> getPersone(Map<String, ?> query) {
        return getAce().getPersone(query);
    }

    public List<PersonaWebDto> find(Map<String, ?> query) {
        return getAce().find(query);
    }

    public PersonaEntitaOrganizzativaWebDto personaEntitaOrganizzativaById(int id) {
        return getAce().personaEntitaOrganizzativaById(id);
    }

    public List<RuoloWebDto> ruoliAttivi(String username) {
        return getAce().ruoliAttivi(username);
    }

    public List<EntitaOrganizzativaWebDto> listaIstitutiAttivi() {
        String stringDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        return getAce().listaIstitutiAttivi(stringDate).getItems();
    }

    public List<EntitaOrganizzativaWebDto> entitaOrganizzativaFindByTerm(String term) {
        return getAce().findIstitutiByTerm(term).getItems();
    }

}
