package it.cnr.si.service;

import feign.Feign;
import feign.FeignException;
import feign.auth.BasicAuthRequestInterceptor;
import feign.form.FormEncoder;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.Ace;
import it.cnr.si.repository.anagrafica.Siper;
import it.cnr.si.service.dto.anagrafica.UserInfoDto;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.UtenteWebDto;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Conditional;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Optional;

/**
 * Chi utilizza questa classe deve necessariamente definire all'interno della propria applicazione
 * le seguenti properties
 * <p>
 * siper.url, siper.username, siper.password
 * <p>
 * Altrimenti l'avvio dell'applicazione fallisce con errore
 * No qualifying bean of type [it.cnr.si.service.SiperService] found for dependency [it.cnr.si.service.SiperService]
 */
@Service
@Conditional(SiperURLCondition.class)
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
    private final AceService aceService;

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

        Optional<UtenteWebDto> optUtenteWebDto = Optional.ofNullable(aceService.getUtenteDtoByUsername(username));

        //Recupero prima le informazioni da ACE
        Optional<PersonaWebDto> optPersonaWebDto = Optional.empty();
        try {
            optPersonaWebDto = Optional.ofNullable(aceService.getPersonaWebDtoByUsername(username));
        } catch (FeignException e) {
            if (!e.getMessage().contains("[404") && !e.getMessage().contains("] during [GET]"))
                throw e;
        }

        //Se almeno un record esiste vuol dire che ho i permessi di vedere l'utente e cerco le informazioni mancanti su siper
        if (optPersonaWebDto.isPresent() || optUtenteWebDto.isPresent()) {
            //Dati recuperati da Persona di ACE
            optPersonaWebDto.flatMap(el -> Optional.ofNullable(el.getLastSede())).ifPresent(sede -> {
                userInfoDto.setCodice_sede(sede.getIdnsip());
                userInfoDto.setSigla_sede(sede.getSigla());
                userInfoDto.setStruttura_appartenenza(sede.getDenominazione());

                if (sede.getIndirizzoPrincipale() != null) {
                    userInfoDto.setCitta_sede(sede.getIndirizzoPrincipale().getComune() + " (" +
                            sede.getIndirizzoPrincipale().getSiglaProvincia() + ") CAP " +
                            sede.getIndirizzoPrincipale().getCap());
                }
                userInfoDto.setCodice_uo(sede.getCdsuo());
            });

            optPersonaWebDto.ifPresent(personaWebDto -> {
                if (Optional.ofNullable(personaWebDto.getDipendente()).orElse(Boolean.FALSE).equals(Boolean.TRUE)) {
                    userInfoDto.setLivello_profilo(personaWebDto.getLivello());
                    userInfoDto.setMatricola(personaWebDto.getMatricola());
                }
                userInfoDto.setNome(personaWebDto.getNome());
                userInfoDto.setCognome(personaWebDto.getCognome());
                userInfoDto.setCodice_fiscale(personaWebDto.getCodiceFiscale());
                userInfoDto.setSesso(personaWebDto.getSesso());

                DateTimeFormatter dateFormatter = DateTimeFormatter
                        .ofPattern("yyyy-MM-dd", Locale.ITALIAN)
                        .withZone(ZoneId.of("Europe/Rome"));

                userInfoDto.setData_nascita(Optional.ofNullable(personaWebDto.getDataNascita()).map(el->el.format(dateFormatter)).orElse(null));
            });

            //Dati recuperati da Utente di ACE
            optUtenteWebDto.ifPresent(utenteDto -> {
                userInfoDto.setUid(utenteDto.getUsername());
                userInfoDto.setEmail_comunicazioni(utenteDto.getEmail());
            });

            //Aggiorno le ultime informazioni con quelle presenti in SIPER
            Optional<UserInfoDto> optUserInfoDtoSiper = Optional.ofNullable(this.getUserInfo(username));

            optUserInfoDtoSiper.ifPresent(userInfoDtoSiper -> {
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
            });

            //In caso di utente applicativo (es.app.missioni) valorizzo i campi sede/cognome e nome con i valori
            //restituiti da Siper
            if (!optPersonaWebDto.isPresent() && optUserInfoDtoSiper.isPresent()) {
                if (!Optional.ofNullable(userInfoDto.getSigla_sede()).isPresent())
                    userInfoDto.setSigla_sede(optUserInfoDtoSiper.get().getSigla_sede());
                if (!Optional.ofNullable(userInfoDto.getCognome()).isPresent())
                    userInfoDto.setCognome(optUserInfoDtoSiper.get().getCognome());
                if (!Optional.ofNullable(userInfoDto.getNome()).isPresent())
                    userInfoDto.setNome(optUserInfoDtoSiper.get().getNome());
            }
        }
        return userInfoDto;
    }
}
