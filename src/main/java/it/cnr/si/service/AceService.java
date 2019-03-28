package it.cnr.si.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import feign.Feign;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.Ace;
import it.cnr.si.repository.anagrafica.TokenRequestInterceptor;
import it.cnr.si.service.dto.anagrafica.base.NodeDto;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.enums.TipiEntitaOrganizzativa;
import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.PersonaEntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.RuoloUtenteWebDto;
import it.cnr.si.service.dto.anagrafica.letture.RuoloWebDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoEntitaOrganizzativaDto;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.annotation.PostConstruct;
import lombok.val;
import net.dongliu.gson.GsonJava8TypeAdapterFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AceService {

  @Value("${ace.url}")
  private String baseUrl;
  @Value("${ace.username}")
  private String clientUsername;
  @Value("${ace.password}")
  private String clientPassword;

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
        .requestInterceptor(
            new TokenRequestInterceptor(authService, clientUsername, clientPassword))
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

  public PageDto<EntitaOrganizzativaWebDto> entitaOrganizzativaFind(Integer page, Integer offset,
      String term, LocalDate data, Integer tipo) {

    Map<String, Object> params = new HashMap<>();
    params.put("page", page);
    params.put("offset", offset);
    params.put("term", term);
    params.put("data", data);
    params.put("tipo", tipo);

    params.values().removeIf(Objects::isNull);

    return ace.entitaOrganizzativaFind(params);
  }

  public List<EntitaOrganizzativaWebDto> listaIstitutiAttivi() {

    final int idIstituto = getIdTipoEo(TipiEntitaOrganizzativa.ISTITUTO);
    return entitaOrganizzativaFind(null, null, null, LocalDate.now(), idIstituto)
        .getItems();
  }

  public List<EntitaOrganizzativaWebDto> entitaOrganizzativaFindByTerm(String term) {
    return entitaOrganizzativaFind(null, null, term, null, null).getItems();
  }

  public List<NodeDto> getGerarchiaIstituti() {

    final int tipoGerarchiaScientifica = 1;
    Map<String, Object> queryParams = new HashMap<>();
    queryParams.putIfAbsent("tipo", tipoGerarchiaScientifica);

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

    final int tipoGerarchiaScientifica = 2;
    Map<String, Object> queryParams = new HashMap<>();
    queryParams.putIfAbsent("tipo", tipoGerarchiaScientifica);

    return ace.getGerarchia(queryParams);
  }

  public List<NodeDto> getGerarchiaScientifica() {
    final int tipoGerarchiaScientifica = 1;
    Map<String, Object> queryParams = new HashMap<>();
    queryParams.putIfAbsent("tipo", tipoGerarchiaScientifica);
    return ace.getGerarchia(queryParams);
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

}
