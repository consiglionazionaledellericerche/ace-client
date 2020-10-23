package it.cnr.si.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import feign.*;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.*;
import it.cnr.si.service.dto.anagrafica.UserInfoDto;
import it.cnr.si.service.dto.anagrafica.base.NodeDto;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.base.Select2Dto;
import it.cnr.si.service.dto.anagrafica.enums.TipiEntitaOrganizzativa;
import it.cnr.si.service.dto.anagrafica.enums.TipoAppartenenza;
import it.cnr.si.service.dto.anagrafica.letture.*;
import it.cnr.si.service.dto.anagrafica.scritture.*;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleEntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimplePersonaWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleRuoloWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleUtenteWebDto;
import lombok.val;
import net.dongliu.gson.GsonJava8TypeAdapterFactory;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
@ConditionalOnProperty(name = "ace.url")
public class AceService {

  private final org.slf4j.Logger log = LoggerFactory.getLogger(AceService.class);

  @Value("${ace.url}")
  private String baseUrl;

  @Autowired
  private RequestInterceptor tokenRequestInterceptor;
  @Autowired
  private AuthenticationOnlyErrorDecoder authenticationOnlyErrorDecoder;
  @Autowired
  private ReauthenticateRetryer reauthenticateRetryer;

  @Autowired
  private SiperService siperService;

  private Ace ace;

  @Autowired
  public AceService(SiperService siperService) {
    this.siperService = siperService;
  }

  @PostConstruct
  public void init() {

    DateTimeFormatter formatter = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:mm:ss.SSS", Locale.ITALIAN)
            .withZone(ZoneId.of("Europe/Rome"));

    GsonJava8TypeAdapterFactory typeAdapterFactory = new GsonJava8TypeAdapterFactory()
            .setInstantFormatter(formatter);

    Gson gsonParser = new GsonBuilder().registerTypeAdapterFactory(typeAdapterFactory).create();

    log.info("Building AceService connection with {}", baseUrl);

    ace = Feign.builder()
//            .logger(new Logger.JavaLogger())
//            .logLevel(Logger.Level.FULL)
            .decoder(new GsonDecoder(gsonParser))
            .encoder(new GsonEncoder(gsonParser))
            .requestInterceptor(tokenRequestInterceptor)
            .errorDecoder(authenticationOnlyErrorDecoder)
            .retryer(reauthenticateRetryer)
            .target(Ace.class, baseUrl);
  }

  public SimplePersonaWebDto getPersonaByUsername(String username) {
    return ace.personaByUsernameV2(username);
  }

  public PersonaWebDto personaById(int id) {
    return ace.personaById(id);
  }

  public SimpleUtenteWebDto getUtente(String username) {
    return ace.getUtenteByUsernameV2(username);
  }

  public UtenteDto getUtente(Integer id) {
    return ace.getUtenteById(id);
  }

  public List<SimpleUtenteWebDto> searchUtenti(Map<String, ?> query) {
    return ace.getUtenti(query);
  }

  public Select2Dto<PersonaWebDto> selectPerson(String term) {
    return ace.selectPerson(term);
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

  public List<PersonaEntitaOrganizzativaWebDto> personaEntitaOrganizzativaFind(
          Integer id,
          LocalDate dataUva,
          Integer entitaOrganizzativa,
          Integer persona,
          TipoAppartenenza tipoAppartenenza,
          LocalDate inizioValidita,
          LocalDate fineValidita,
          String provvedimento,
          String note
  ) {

    Map<String, Object> params = new HashMap<>();
    params.put("id", id);
    params.put("dataUva", dataUva);
    params.put("entitaOrganizzativa", entitaOrganizzativa);
    params.put("persona", persona);
    params.put("tipoAppartenenza", tipoAppartenenza);
    params.put("inizioValidita", inizioValidita);
    params.put("fineValidita", fineValidita);
    params.put("provvedimento", provvedimento);
    params.put("note", note);
    params.values().removeIf(Objects::isNull);

    return personaEntitaOrganizzativaFind(params);
  }

  public List<PersonaEntitaOrganizzativaWebDto> personaEntitaOrganizzativaFind(Map<String, Object> params) {
    return ace.personaEntitaOrganizzativaFind(params);
  }

  public List<SimpleRuoloWebDto> ruoliAttivi(String username) {
    return ace.ruoliAttivi(username);
  }

  public List<BossDto> ruoliEoAttivi(String username) {
    return ace.ruoliEoAttivi(username);
  }

  public List<PersonaWebDto> getUtentiInRuoloEo(String siglaRuolo, int idEo) {
    Map<String, Object> params = new HashMap<>();

    params.put("siglaRuolo", siglaRuolo);
    params.put("idEntitaorganizzativa", idEo);
    params.values().removeIf(Objects::isNull);

    return ace.utentiInRuoloEo(params);
  }

  public List<BossDto> getUtentiInRuoloCnr(String siglaRuolo) {
    Map<String, Object> params = new HashMap<>();

    params.put("data", LocalDate.now());
    params.put("ruolo", siglaRuolo);
    params.values().removeIf(Objects::isNull);

    return ace.ruoloPersonaFind(params);
  }

  public ArrayList<BossDto> ruoloUtente(String persona) {
    return ace.ruoloUtente(persona);
  }

  public SimpleRuoloWebDto getRuoloBySigla(String sigla) {
    return ace.ruoloBySigla(sigla);
  }

  public SimpleEntitaOrganizzativaWebDto entitaOrganizzativaById(int id) {
    return ace.entitaOrganizzativaById(id);
  }

  public List<SimpleEntitaOrganizzativaWebDto> entitaOrganizzativaFind(Integer offset, String term, LocalDate data, Integer tipo) {
    Map<String, Object> params = new HashMap<>();
    params.put("offset", offset);
    params.put("term", term);
    params.put("data", data);
    params.put("tipo", tipo);

    params.values().removeIf(Objects::isNull);

    return ace.entitaOrganizzativaFind(params);
  }

  public List<SimpleEntitaOrganizzativaWebDto> listaIstitutiAttivi() {
    final int idIstituto = getIdTipoEo(TipiEntitaOrganizzativa.ISTITUTO);
    return entitaOrganizzativaFind(null, null, LocalDate.now(), idIstituto);
  }

  public List<SimpleEntitaOrganizzativaWebDto> entitaOrganizzativaFindByTerm(String term) {
    return entitaOrganizzativaFind(null, term, null, null);
  }

  public List<NodeDto> getGerarchiaIstituti() {

    final int tipoGerarchia = 1;
    Map<String, Object> queryParams = new HashMap<>();
    queryParams.put("tipo", tipoGerarchia);

    // Recupero di tutta la gerarchia
    val roots = ace.getGerarchia(queryParams);
    List<NodeDto> istituti = new ArrayList<>();

    final int idIstituto = getIdTipoEo(TipiEntitaOrganizzativa.ISTITUTO);

    // filtro della gerarchia in modo da avere solo gli istituti
    roots.forEach(root -> {
      val institutes = TreeExplorer.traverse(root)
              .filter(nodeDto -> nodeDto.entitaOrganizzativa.getTipo().getId().equals(idIstituto))
              .collect(Collectors.toList());
      istituti.addAll(institutes);
    });

    return istituti;
  }

  public List<NodeDto> getGerarchiaUffici() {

    final int tipoGerarchia = 2;
    Map<String, Object> queryParams = new HashMap<>();
    queryParams.put("tipo", tipoGerarchia);

    return ace.getGerarchia(queryParams);
  }

  public List<NodeDto> getGerarchiaScientifica() {
    final int tipoGerarchia = 1;
    Map<String, Object> queryParams = new HashMap<>();
    queryParams.put("tipo", tipoGerarchia);
    return ace.getGerarchia(queryParams);
  }

  public List<GerarchiaWebDto> getParentsForEo(long id) {

    List<NodeDto> roots = ace.getAlberoPerEntitaOrganizzativa(id, LocalDate.now(), null);

    return TreeExplorer.traverse(roots.get(0))
            .filter(node -> node.entitaOrganizzativa.getId() == id)
            .map(eoNode -> ace.getGerarchiaById(eoNode.gerarchiaId))
            .collect(Collectors.toList());
  }



  public List<TipoEntitaOrganizzativaDto> getTipiEo(Integer page, Integer offset, String descr,
                                                    LocalDate data, LocalDate inizio, LocalDate fine) {
    Map<String, Object> params = new HashMap<>();
    params.put("page", page);
    params.put("offset", offset);
    params.put("descr", descr);
    params.put("data", data);
    params.put("inizio", inizio);
    params.put("fine", fine);

    params.values().removeIf(Objects::isNull);

    return ace.tipiEntitaOrganizzativa(params).getItems();
  }

  public Integer getIdTipoEo(TipiEntitaOrganizzativa tipoEo) {
    // In Teoria l'id dei tipi su ace non dovrebbe mai cambiare...in teoria
    Optional<TipoEntitaOrganizzativaDto> tipo = getTipiEo(null, null, tipoEo.getDescr(), null,
            null, null)
            .stream()
            // Per essere sicuri che il server abbia dato la risposta sperata
            .filter(t -> t.getDescr().equals(tipoEo.getDescr()))
            .findAny();
    if (!tipo.isPresent()) {
      throw new RuntimeException(
              String.format("impossibile recuperare l'id del tipo %s dal server", tipoEo.getDescr()));
    }
    return tipo.get().getId();
  }

  public RuoloPersonaWebDto associaRuoloPersona(Integer idRuolo, Integer idPersona, Integer idEo) {
    return associaRuoloPersona(idRuolo, idPersona, idEo,
            null, null, false, false, null, null);
  }

  public RuoloPersonaWebDto associaRuoloPersona(
          Integer idRuolo,
          Integer idPersona,
          Integer idEo,
          LocalDate inizioValidita,
          LocalDate fineValidita,
          boolean delega,
          boolean admin,
          String provvedimento,
          String note) {

    RuoloPersonaDto dto = new RuoloPersonaDto();

    dto.setPersona(idPersona);
    dto.setEntitaOrganizzativa(idEo);
    dto.setRuolo(idRuolo);
    dto.setInizioValidita(inizioValidita);
    dto.setFineValidita(fineValidita);
    dto.setDelega(delega);
    dto.setAdmin(admin);
    dto.setProvvedimento(provvedimento);
    dto.setNote(note);

    return associaRuoloPersona(dto);

  }

  public RuoloPersonaWebDto associaRuoloPersona(RuoloPersonaDto dto) {
    return ace.associaRuoloPersona(dto);
  }
  
  public List<TipoGerarchiaDto> tipiGerarchiaAppartenenza(Integer id) {
    return ace.tipiGerarchiaAppartenenza(id);
  }

  public BossDto findResponsabileStruttura(String username) {
    return ace.findResponsabileStruttura(username);
  }

  public BossDto findResponsabileStruttura(String username, String siglaRuolo) {
    return ace.findResponsabileStruttura(username, siglaRuolo);
  }

  public BossDto findResponsabileStruttura(String username, LocalDate dateRif) {
    return ace.findResponsabileStruttura(username, dateRif);
  }

  public BossDto findResponsabileStruttura(String username, LocalDate dateRif, TipoAppartenenza tipoAppartenenza) {
    return ace.findResponsabileStruttura(username, dateRif, tipoAppartenenza);
  }

  public BossDto findResponsabileStruttura(String username, LocalDate dateRif, TipoAppartenenza tipoAppartenenza, String siglaRuolo) {
    return ace.findResponsabileStruttura(username, siglaRuolo, dateRif, tipoAppartenenza);
  }

  public BossDto findResponsabileUtente(String username) {
    return ace.findResponsabileUtente(username);
  }

  public BossDto findResponsabileUtente(String username, String siglaRuolo) {
    return ace.findResponsabileUtente(username, siglaRuolo);
  }

  public BossDto findResponsabileUtente(String username, LocalDate dateRif) {
    return ace.findResponsabileUtente(username, dateRif);
  }

  public BossDto findResponsabileUtente(String username, LocalDate dateRif, TipoAppartenenza tipoAppartenenza) {
    return ace.findResponsabileUtente(username, dateRif, tipoAppartenenza);
  }

  public BossDto findResponsabileUtente(String username, LocalDate dateRif, TipoAppartenenza tipoAppartenenza, String siglaRuolo) {
    return ace.findResponsabileUtente(username, siglaRuolo, dateRif, tipoAppartenenza);
  }

  public UserInfoDto getUserInfoByUsername(String username) {
    UserInfoDto userInfoDto = new UserInfoDto();

    //Recupero prima le informazioni da ACE
    PersonaWebDto personaWebDto = ace.personaByUsername(username);
    UtenteDto utenteDto = ace.getUtenteByUsername(username);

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
      UserInfoDto userInfoDtoSiper = siperService.getUserInfo(username);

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
    }
    return userInfoDto;
  }

  public BossDto findPersoneIstituto(String cdsuo, LocalDate dateRif, TipoAppartenenza tipoAppartenenza) {
    return ace.findPersoneIstituto(cdsuo, dateRif, tipoAppartenenza);
  }
}
