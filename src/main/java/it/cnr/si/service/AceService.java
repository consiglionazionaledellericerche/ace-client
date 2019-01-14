package it.cnr.si.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import feign.Feign;
import feign.Param;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.Ace;
import it.cnr.si.repository.anagrafica.TokenRequestInterceptor;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.letture.*;
import net.dongliu.gson.GsonJava8TypeAdapterFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class AceService {

    @Value("${ace.url}")
    private String baseUrl;
    @Value("${ace.username}")
    private String username;
    @Value("${ace.password}")
    private String password;

    private AuthService authService;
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

        Gson gsonParser = new GsonBuilder().registerTypeAdapterFactory(typeAdapterFactory).create();

        ace = Feign.builder()
                .requestInterceptor(new TokenRequestInterceptor(authService, username, password))
                .decoder(new GsonDecoder(gsonParser))
                .encoder(new GsonEncoder(gsonParser))
                .target(Ace.class, baseUrl);

    }

    public PersonaWebDto getPersonaByUsername(String username) {
        return ace.personaByUsername(username);
    }

    public PersonaWebDto personaById(int id) {
        return ace.personaById(id);
    }

    public PersonaWebDto personaByUsername(String username) {
        return ace.personaByUsername(username);
    }

    public PageDto<PersonaWebDto> getPersone(Map<String, ?> query) {
        return ace.getPersone(query);
    }

    public List<PersonaWebDto> find(Map<String, ?> query) {
        return ace.find(query);
    }

    public PersonaEntitaOrganizzativaWebDto personaEntitaOrganizzativaById(int id) {
        return ace.personaEntitaOrganizzativaById(id);
    }

    public List<RuoloWebDto> ruoliAttivi(String username) {
        return ace.ruoliAttivi(username);
    }

    public List<EntitaOrganizzativaWebDto> listaIstitutiAttivi() {
        String stringDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        return ace.listaIstitutiAttivi(stringDate).getItems();
    }

    public List<EntitaOrganizzativaWebDto> entitaOrganizzativaFindByTerm(String term) {
        return ace.findIstitutiByTerm(term).getItems();
    }

    public List<PersonaWebDto> getUtentiInRuoloEo(int idRuolo, int idEo) {
        return ace.utentiInRuoloEo(idRuolo, idEo);
    }

    public ArrayList<RuoloUtenteWebDto> ruoloUtente(String persona) {
        return ace.ruoloUtente(persona);
    }

    public RuoloWebDto getRuoloBySigla(String sigla) {
        return ace.ruoloBySigla(sigla);
    }

    public EntitaOrganizzativaWebDto entitaOrganizzativaById(int id) {
        return ace.entitaOrganizzativaById(id);
    }

    public RisultatoRicercaWebDto<EntitaOrganizzativaWebDto> entitaOrganizzativaFind(String term) {
        return ace.entitaOrganizzativaFind(term);
    }


}
