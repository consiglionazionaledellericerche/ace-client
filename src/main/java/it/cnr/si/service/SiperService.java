package it.cnr.si.service;

import feign.Feign;
import feign.auth.BasicAuthRequestInterceptor;
import feign.form.FormEncoder;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.Ace;
import it.cnr.si.repository.anagrafica.Siper;
import it.cnr.si.service.dto.anagrafica.UserInfoDto;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import it.cnr.si.service.dto.anagrafica.scritture.UtenteDto;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Optional;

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

    private final org.slf4j.Logger log = LoggerFactory.getLogger(SiperService.class);

    @Value("${siper.url}")
    private String baseUrl;
    @Value("${siper.username}")
    private String username;
    @Value("${siper.password}")
    private String password;

    private Siper siper;

    @Autowired
    private AceService aceService;

    private Ace ace;

    @Autowired
    public SiperService(AceService aceService) {
        this.aceService = aceService;
    }

    @PostConstruct
    private void init() {
        log.info("Building SiperService connection with {}", baseUrl);

        siper = Feign.builder()
                .requestInterceptor(new BasicAuthRequestInterceptor(username, password))
                .decoder(new GsonDecoder())
                .encoder(new FormEncoder(new GsonEncoder()))
                .target(Siper.class, baseUrl);
    }

    public UserInfoDto getUserInfo(String username) {
        return siper.getUserInfo(username);
    }

    public UserInfoDto getUserInfoByUsername(String username) {
        UserInfoDto userInfoDto = new UserInfoDto();

        //Recupero prima le informazioni da ACE
        PersonaWebDto personaWebDto = aceService.getPersonaWebDtoByUsername(username);
        UtenteDto utenteDto = aceService.getUtenteDtoByUsername(username);

        //Se almeno un record esiste vuol dire che ho i permessi di vedere l'utente e cerco le informazioni mancanti su siper
        if (Optional.ofNullable(personaWebDto).isPresent() || Optional.ofNullable(utenteDto).isPresent()) {
            //Dati recuperati da Persona di ACE
            if (personaWebDto.getSede() != null) {
                userInfoDto.setCodice_sede(personaWebDto.getSede().getIdnsip());
                userInfoDto.setSigla_sede(personaWebDto.getSede().getSigla());
                userInfoDto.setStruttura_appartenenza(personaWebDto.getSede().getDenominazione());

                if (personaWebDto.getSede().getIndirizzoPrincipale() != null) {
                    userInfoDto.setCitta_sede(personaWebDto.getSede().getIndirizzoPrincipale().getComune() + " (" +
                            personaWebDto.getSede().getIndirizzoPrincipale().getSiglaProvincia() + ") CAP " +
                            personaWebDto.getSede().getIndirizzoPrincipale().getCap());

                }
                userInfoDto.setCodice_uo(personaWebDto.getSede().getCdsuo());
            }

            userInfoDto.setLivello_profilo(personaWebDto.getLivello());
            userInfoDto.setMatricola(personaWebDto.getMatricola());
            userInfoDto.setNome(personaWebDto.getNome());
            userInfoDto.setCognome(personaWebDto.getCognome());
            userInfoDto.setCodice_fiscale(personaWebDto.getCodiceFiscale());
            userInfoDto.setSesso(personaWebDto.getSesso());

            DateTimeFormatter dateFormatter = DateTimeFormatter
                    .ofPattern("yyyy-MM-dd", Locale.ITALIAN)
                    .withZone(ZoneId.of("Europe/Rome"));

            userInfoDto.setData_nascita(personaWebDto.getDataNascita().format(dateFormatter));

            //Dati recuperati da Utente di ACE
            userInfoDto.setUid(utenteDto.getUsername());
            userInfoDto.setEmail_comunicazioni(utenteDto.getEmail());

            //Aggiorno le ultime informazioni con quelle presenti in SIPER
            UserInfoDto userInfoDtoSiper = this.getUserInfo(username);

            userInfoDto.setComune_nascita(userInfoDtoSiper.getComune_nascita());
            userInfoDto.setProvincia_nascita(userInfoDtoSiper.getProvincia_nascita());
            userInfoDto.setNazione_nascita(userInfoDtoSiper.getNazione_nascita());
            userInfoDto.setFl_cittadino_italiano(userInfoDtoSiper.getFl_cittadino_italiano());
            userInfoDto.setIndirizzo_residenza(userInfoDtoSiper.getIndirizzo_residenza());
            userInfoDto.setNum_civico_residenza(userInfoDtoSiper.getNum_civico_residenza());
            userInfoDto.setCap_residenza(userInfoDtoSiper.getCap_residenza());
            userInfoDto.setComune_residenza(userInfoDtoSiper.getComune_residenza());
            userInfoDto.setProvincia_residenza(userInfoDtoSiper.getProvincia_residenza());
            userInfoDto.setNazione_residenza(userInfoDtoSiper.getNazione_residenza());
            userInfoDto.setIndirizzo_comunicazioni(userInfoDtoSiper.getIndirizzo_comunicazioni());
            userInfoDto.setNum_civico_comunicazioni(userInfoDtoSiper.getNum_civico_comunicazioni());
            userInfoDto.setCap_comunicazioni(userInfoDtoSiper.getCap_comunicazioni());
            userInfoDto.setComune_comunicazioni(userInfoDtoSiper.getComune_comunicazioni());
            userInfoDto.setProvincia_comunicazioni(userInfoDtoSiper.getProvincia_comunicazioni());
            userInfoDto.setNazione_comunicazioni(userInfoDtoSiper.getNazione_comunicazioni());
            userInfoDto.setTelefono_comunicazioni(userInfoDtoSiper.getTelefono_comunicazioni());
            userInfoDto.setProfilo(userInfoDtoSiper.getProfilo());
            userInfoDto.setUid(userInfoDtoSiper.getUid());
        }
        return userInfoDto;
    }
}
