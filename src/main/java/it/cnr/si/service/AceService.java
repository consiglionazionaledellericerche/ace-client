package it.cnr.si.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import feign.Feign;
import feign.FeignException;
import feign.RequestInterceptor;
import feign.Retryer;
import feign.codec.ErrorDecoder;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import it.cnr.si.repository.anagrafica.Ace;
import it.cnr.si.service.dto.anagrafica.UserInfoDto;
import it.cnr.si.service.dto.anagrafica.base.NodeDto;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.base.Select2Dto;
import it.cnr.si.service.dto.anagrafica.enums.TipiEntitaOrganizzativa;
import it.cnr.si.service.dto.anagrafica.enums.TipiGerarchia;
import it.cnr.si.service.dto.anagrafica.enums.TipoAppartenenza;
import it.cnr.si.service.dto.anagrafica.letture.*;
import it.cnr.si.service.dto.anagrafica.scritture.*;
import it.cnr.si.service.dto.anagrafica.simpleweb.*;
import lombok.val;
import net.dongliu.gson.GsonJava8TypeAdapterFactory;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Conditional;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Conditional(AceURLCondition.class)
public class AceService {

    private final org.slf4j.Logger log = LoggerFactory.getLogger(AceService.class);

    @Value("${ace.url}")
    private String baseUrl;

    @Autowired
    private RequestInterceptor tokenRequestInterceptor;
    @Autowired
    @Qualifier("authenticationOnlyErrorDecoder")
    private ErrorDecoder authenticationOnlyErrorDecoder;
    @Autowired
    @Qualifier("reauthenticateRetryer")
    private Retryer reauthenticateRetryer;

    private Ace ace;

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

    protected PersonaWebDto getPersonaWebDtoByUsername(String username) {
        return ace.personaByUsername(username);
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

    protected UtenteWebDto getUtenteDtoByUsername(String username) {
        return ace.getUtenteByUsername(username);
    }

    public UtenteWebDto getUtente(Integer id) {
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

    public List<SsoModelWebDto> ruoliSsoAttivi(String username) {
        return ace.ruoliSsoAttivi(username);
    }

    public List<SsoModelWebDto> ruoliSsoAttivi(String username, String siglaContesto) {
        return ace.ruoliSsoAttivi(username, siglaContesto);
    }
    public List<SsoModelWebDto> ruoliSsoAttivi(String username, String siglaContesto, Boolean dettaglioEntita) {
        return ace.ruoliSsoAttivi(username, siglaContesto, dettaglioEntita);
    }

    public List<SimpleUtenteWebDto> getUtentiInRuoloEo(String siglaRuolo, int idEo) throws RuntimeException {
        return this.getUtentiInRuoloEo(siglaRuolo, idEo, LocalDate.now());
    }

    public List<SimpleUtenteWebDto> getUtentiInRuoloEo(String siglaRuolo, int idEo, LocalDate data) throws RuntimeException {
        try {
            Map<String, Object> params = new HashMap<>();

            params.put("siglaRuolo", siglaRuolo);
            params.put("entitaorganizzativa", idEo);
            params.put("data", Optional.ofNullable(data).orElse(LocalDate.now()));
            params.values().removeIf(Objects::isNull);

            return ace.utentiInRuoloEo(params);
        } catch (FeignException e) {
            throw new RuntimeException(String.format("Error call services: responseCode: %s message %s.", e.status(), e.getMessage()), e);
        }
    }

    public List<BossDto> getUtentiInRuoloCnr(String siglaRuolo) {
        Map<String, Object> params = new HashMap<>();

        params.put("data", LocalDate.now());
        params.put("siglaRuolo", siglaRuolo);
        params.values().removeIf(Objects::isNull);

        return ace.ruoloPersonaFind(params);
    }

    public List<PersonaWebDto> findPersoneInSiglaRuoloInEO(Integer idEo, String siglaRuolo) {
        Map<String, Object> params = new HashMap<>();

        params.put("idEntitaorganizzativa", idEo);
        params.put("siglaRuolo", siglaRuolo);
        
        return ace.findPersoneInSiglaRuoloInEO(params);
    }
    
    public ArrayList<BossDto> ruoliUtenteAttivi(String username) {
        return ace.ruoliUtenteAttivi(username);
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

    public List<SimpleEntitaOrganizzativaWebDto> getAllEntitaOrganizzativeTree(TipiGerarchia tipoGerarchia, LocalDate dateRif) {
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("siglaTipoGerarchia", tipoGerarchia.getSigla());
        queryParams.put("dateRif", dateRif);

        return ace.getAllEntitaOrganizzativeTree(queryParams);
    }

    public List<NodeDto> getGerarchiaIstituti() {
        final int tipoGerarchia = ace.tipoGerarchiaBySigla(TipiGerarchia.STRUTTURA_SCIENTIFICA.getSigla()).getId();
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

        final int tipoGerarchia = ace.tipoGerarchiaBySigla(TipiGerarchia.AMMINISTRAZIONE_CENTRALE.getSigla()).getId();
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.put("tipo", tipoGerarchia);

        return ace.getGerarchia(queryParams);
    }

    public List<NodeDto> getGerarchiaScientifica() {
        final int tipoGerarchia = ace.tipoGerarchiaBySigla(TipiGerarchia.STRUTTURA_SCIENTIFICA.getSigla()).getId();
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

    public BossDto findResponsabileStrutturaByCodiceSede(String codiceSede, LocalDate dateRif, String siglaRuolo) {
        return ace.findResponsabileStrutturaByCodiceSede(codiceSede, siglaRuolo, dateRif);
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

    public List<SimpleUtenteWebDto> findUtentiIstituto(String cdsuo, LocalDate dateRif, TipoAppartenenza tipoAppartenenza) {
        return ace.findUtentiIstituto(cdsuo, dateRif, tipoAppartenenza);
    }

    public List<SimpleUtenteWebDto> findUtentiCdsuo(String cdsuo, LocalDate dateRif, TipoAppartenenza tipoAppartenenza) {
        return ace.findUtentiCdsuo(cdsuo, dateRif, tipoAppartenenza);
    }

    public List<SimpleUtenteWebDto> findUtentiCessatiCdsuo(String cdsuo, LocalDate dateRif, TipoAppartenenza tipoAppartenenza) {
        return ace.findUtentiCessatiCdsuo(cdsuo, dateRif, tipoAppartenenza);
    }

    public List<SimpleEntitaOrganizzativaWebDto> findEntitaOrganizzativeStruttura(String username, LocalDate dateRif, TipoAppartenenza tipoAppartenenza) {
        return ace.findEntitaOrganizzativeStruttura(username, dateRif, tipoAppartenenza);
    }

    public List<SimpleRuoloUtenteMigraWebDto> findRuoloUtenteByDuva(LocalDate dataFrom, String siglaContesto) {
        return ace.findRuoloUtenteByDuva(dataFrom, siglaContesto);
    }

    public String getPersonaId(Integer matricola) {
        return ace.getPersonaId(matricola);
    }

    public String getPersonaId(String codfis) {
        return ace.getPersonaId(codfis);
    }

    public String getSedeIdByIdNsip(String idnsip) {
        return ace.getSedeIdByIdNsip(idnsip);
    }

    public String getSedeIdByCdsUo(String cdsuo) {
        return ace.getSedeIdByCdsUo(cdsuo);
    }

    public PersonaWebDto savePersona(PersonaDto personaDto) {
        return ace.savePersona(personaDto);
    }

    public PersonaWebDto updatePersona(PersonaDto personaDto) {
        return ace.updatePersona(personaDto);
    }

    public UtenteWebDto createUtente(UtenteDto x) {
        return ace.createUtente(x);
    }

    public PersonaEntitaOrganizzativaWebDto savePersonaEntitaOrganizzativa(PersonaEntitaOrganizzativaDto personaEntitaOrganizzativaDto) {
        return ace.savePersonaEntitaOrganizzativa(personaEntitaOrganizzativaDto);
    }

    public PersonaEntitaOrganizzativaWebDto updatePersonaEntitaOrganizzativa(PersonaEntitaOrganizzativaDto personaEntitaOrganizzativaDto) {
        return ace.updatePersonaEntitaOrganizzativa(personaEntitaOrganizzativaDto);
    }

    public List<SimpleEntitaOrganizzativaWebDto> getListaDipartimenti() {

        return ace.entitaOrganizzativaFind(new HashMap<>())
                .stream()
                .filter(eo -> "DIP".equals(eo.getTipo().getSigla()))
                .collect(Collectors.toList());

    }

    public UserInfoDto getUserInfoDto(String username) {
        return getUserInfoDto(username, true);
    }


    public UserInfoDto getUserInfoDto(String username, boolean boss) {
        return getUserInfoDto(username, boss, false);
    }
    public UserInfoDto getUserInfoDto(String username, boolean boss, boolean checkLastSede) {
        UserInfoDto userInfoDto = new UserInfoDto();
        userInfoDto.setDipendente(Boolean.FALSE);
        final Optional<SimpleUtenteWebDto> utente = Optional.ofNullable(ace.getUtenteByUsernameV2(username));
        utente.flatMap(simpleUtenteWebDto -> Optional.ofNullable(simpleUtenteWebDto.getPersona()))
                .ifPresent(persona -> {
                    final PersonaWebDto personaById = ace.personaById(persona.getId());
                    userInfoDto.setDipendente(personaById.getDipendente());
                    userInfoDto.setNome(personaById.getNome());
                    userInfoDto.setCognome(personaById.getCognome());
                    userInfoDto.setCodice_fiscale(personaById.getCodiceFiscale());
                    userInfoDto.setProfilo(personaById.getLivelloProfilo());
                    Optional<EntitaOrganizzativaWebDto> sede = Optional.ofNullable(personaById.getSede());
                    if (!sede.isPresent() && checkLastSede) {
                        sede = Optional.ofNullable(personaById.getLastSede());
                    }
                    if (sede.isPresent()) {
                        userInfoDto.setStruttura_appartenenza(sede.get().getDenominazione());
                        userInfoDto.setCodice_sede(sede.get().getIdnsip());
                        userInfoDto.setSigla_sede(sede.get().getSigla());
                        userInfoDto.setCitta_sede(
                                sede
                                        .flatMap(entitaOrganizzativaWebDto -> Optional.ofNullable(entitaOrganizzativaWebDto.getIndirizzoPrincipale()))
                                        .flatMap(indirizzoWebDto -> Optional.ofNullable(indirizzoWebDto.getComune()))
                                        .orElse(null)
                        );
                        userInfoDto.setCodice_uo(sede.get().getCdsuo());
                    }
                    userInfoDto.setLivello_profilo(personaById.getLivello());
                    userInfoDto.setMatricola(personaById.getMatricola());
                    if (boss) {
                        try {
                            userInfoDto.setBoss(
                                    Optional.ofNullable(ace.findResponsabileStruttura(username))
                                            .map(BossDto::getUtente)
                                            .orElse(null)
                            );
                        } catch (FeignException.NotFound | FeignException.NotAcceptable _ex) {
                        }
                    }
                    final Optional<Integer> matricola = Optional.ofNullable(personaById.getMatricola());
                    if (matricola.isPresent() && personaById.getDipendente()) {
                        final DipendenteDto dipendente = ace.getDipendente(matricola.get());
                        userInfoDto.setSesso(dipendente.getDipSesso());
                        userInfoDto.setData_nascita(DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(dipendente.getDipDataNas().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime()));
                        userInfoDto.setComune_nascita(dipendente.getDipComNas());
                        userInfoDto.setProvincia_nascita(dipendente.getDipProvNas());
                        userInfoDto.setNazione_nascita(dipendente.getDipNazNas());
                        userInfoDto.setFl_cittadino_italiano(dipendente.getDipCittAtt().equalsIgnoreCase("I"));
                        userInfoDto.setIndirizzo_residenza(dipendente.getDipIndRes());
                        userInfoDto.setCap_residenza(dipendente.getDipCapRes());
                        userInfoDto.setComune_residenza(dipendente.getDipComRes());
                        userInfoDto.setProvincia_residenza(dipendente.getDipProvRes());
                        userInfoDto.setTelefono_comunicazioni(dipendente.getDipTelRec());
                        if (Optional.ofNullable(dipendente.getDipDataCess()).isPresent()) {
                            userInfoDto.setData_cessazione(DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(dipendente.getDipDataCess().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime()));
                        }
                    }
                });
        userInfoDto.setEmail_comunicazioni(
                utente
                        .flatMap(simpleUtenteWebDto -> Optional.ofNullable(simpleUtenteWebDto.getEmail()))
                        .orElse(null)
        );
        userInfoDto.setUid(
                utente
                        .flatMap(simpleUtenteWebDto -> Optional.ofNullable(simpleUtenteWebDto.getUsername()))
                        .orElse(null)
        );
        return userInfoDto;
    }
}
