package it.cnr.si.repository.anagrafica;

import feign.*;
import it.cnr.si.service.dto.anagrafica.UserInfoDto;
import it.cnr.si.service.dto.anagrafica.base.NodeDto;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.base.Select2Dto;
import it.cnr.si.service.dto.anagrafica.enums.TipoAppartenenza;
import it.cnr.si.service.dto.anagrafica.letture.*;
import it.cnr.si.service.dto.anagrafica.scritture.*;
import it.cnr.si.service.dto.anagrafica.simpleweb.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Headers({"Content-Type: application/json"})
public interface Ace {

    @RequestLine("GET /ace/v1/persona/{id}")
    PersonaWebDto personaById(@Param("id") int id);

    @RequestLine("GET /ace/v1/persona/{username}")
    PersonaWebDto personaByUsername(@Param("username") String username);

    @RequestLine("GET /ace/v2/persona/{username}")
    SimplePersonaWebDto personaByUsernameV2(@Param("username") String username);

    @RequestLine("GET /ace/v1/persona")
    PageDto<PersonaWebDto> getPersone(@QueryMap Map<String, ?> query);

    @RequestLine("GET /ace/v1/persona/find")
    List<PersonaWebDto> find(@QueryMap Map<String, ?> query);

    @RequestLine("GET /ace/v1/persona/select2?term={term}")
    Select2Dto<PersonaWebDto> selectPerson(@Param("term") String term);

    @RequestLine("POST /ace/v1/persona/create")
    PersonaWebDto savePersona(PersonaDto personaDto);

    @RequestLine("PUT /ace/v1/persona/update")
    PersonaWebDto updatePersona(PersonaDto personaDto);

    @RequestLine("DELETE /ace/v1/persona/delete/{id}")
    Response deletePersona(@Param("id") int id);

    @RequestLine("GET /ace/v1/personaentitaorganizzativa/{id}")
    PersonaEntitaOrganizzativaWebDto personaEntitaOrganizzativaById(@Param("id") int id);

    @RequestLine("POST /ace/v1/personaentitaorganizzativa/create")
    PersonaEntitaOrganizzativaWebDto savePersonaEntitaOrganizzativa(
            PersonaEntitaOrganizzativaDto personaDto);

    @RequestLine("PUT /ace/v1/personaentitaorganizzativa/update")
    PersonaEntitaOrganizzativaWebDto updatePersonaEntitaOrganizzativa(
            PersonaEntitaOrganizzativaDto personaDto);

    @RequestLine("GET /ace/v1/personaentitaorganizzativa/find")
    List<PersonaEntitaOrganizzativaWebDto> personaEntitaOrganizzativaFind(@QueryMap Map<String, ?> query);

    @RequestLine("GET /ace/v2/ruolo/ruoliattivi/{username}")
    List<SimpleRuoloWebDto> ruoliAttivi(@Param("username") String username);

    @RequestLine("GET /ace/v2/ruolo/ruoliattivi/eo/{username}")
    List<BossDto> ruoliEoAttivi(@Param("username") String username);

    @RequestLine("GET /ace/v2/ruolo/ruoliattivi/sso/{username}")
    List<SsoModelWebDto> ruoliSsoAttivi(@Param("username") String username);

    @RequestLine("GET /ace/v2/ruolo/ruoliattivi/sso/{username}/{siglaContesto}")
    List<SsoModelWebDto> ruoliSsoAttivi(@Param("username") String username, @Param("siglaContesto") String siglaContesto);

    @RequestLine("GET /ace/v2/ruolo/ruoliattivi/sso/{username}/{siglaContesto}?dettaglioEntita={dettaglioEntita}")
    List<SsoModelWebDto> ruoliSsoAttivi(@Param("username") String username, @Param("siglaContesto") String siglaContesto, @Param("dettaglioEntita") Boolean dettaglioEntita);

    @RequestLine("GET /ace/v1/entitaorganizzativa/search")
    List<SimpleEntitaOrganizzativaWebDto> entitaOrganizzativaFind(@QueryMap Map<String, ?> query);

    @RequestLine("GET /ace/v1/ruoloutente/ruoliattivi/{username}")
    ArrayList<BossDto> ruoliUtenteAttivi(@Param("username") String username);

    @RequestLine("GET /ace/v1/utente/{id}")
    UtenteWebDto getUtenteById(@Param("id") Integer id);

    @RequestLine("GET /ace/v1/utente/{username}")
    UtenteWebDto getUtenteByUsername(@Param("username") String username);

    @RequestLine("GET /ace/v2/utente/{username}")
    SimpleUtenteWebDto getUtenteByUsernameV2(@Param("username") String username);

    @RequestLine("GET /ace/v1/utente/search")
    List<SimpleUtenteWebDto> getUtenti(@QueryMap Map<String, ?> query);

    @RequestLine("GET /ace/v2/ruoloutente/utenti")
    List<SimpleUtenteWebDto> utentiInRuoloEo(@QueryMap Map<String, ?> query);

    @RequestLine("GET /ace/v1/ruolopersona/search")
    List<BossDto> ruoloPersonaFind(@QueryMap Map<String, ?> query);

    @RequestLine("GET /ace/v1/ruolopersona/persone")
    List<PersonaWebDto> findPersoneInSiglaRuoloInEO(@QueryMap Map<String, ?> query);
    
    @RequestLine("GET /ace/v2/ruolo/{sigla}")
    SimpleRuoloWebDto ruoloBySigla(@Param("sigla") String sigla);

    @RequestLine("GET /ace/v1/tipogerarchia/{sigla}")
    TipoGerarchiaDto tipoGerarchiaBySigla(@Param("sigla") String sigla);

    @RequestLine("GET /ace/v2/entitaorganizzativa/{id}")
    SimpleEntitaOrganizzativaWebDto entitaOrganizzativaById(@Param("id") int id);

    @RequestLine("GET /ace/v1/tipoentitaorganizzativa")
    PageDto<TipoEntitaOrganizzativaDto> tipiEntitaOrganizzativa(@QueryMap Map<String, ?> query);

    /**
     * Restituisce la lista dei tipi gerarchia alla quale appartiene la Unità Organizzativa
     *
     * @param id - Identificativo Entità Organizzativa
     * @return Lista dei tipi gerarchia
     */
    @RequestLine("GET /ace/v1/entitaorganizzativa/tipiGerarchia?id={id}")
    List<TipoGerarchiaDto> tipiGerarchiaAppartenenza(@Param("id") long id);

    /**
     * Restituisce l'intero albero di una gerachia alla data richiesta.
     *
     * @param query tipo: int; dateRif: LocalDate;
     * @return L'albero della gerarchia richiesta.
     */
    @RequestLine("GET /ace/v1/gerarchia/tree")
    List<NodeDto> getGerarchia(@QueryMap Map<String, ?> query);

    @RequestLine("GET /ace/v1/gerarchia/tree/entitaorganizzativa/all")
    List<SimpleEntitaOrganizzativaWebDto> getAllEntitaOrganizzativeTree(@QueryMap Map<String, ?> query);

    @RequestLine("POST /ace/v1/ruolopersona/create")
    RuoloPersonaWebDto associaRuoloPersona(RuoloPersonaDto dto);

    @RequestLine("GET /ace/v1/gerarchia/tree/entitaorganizzativa/{id}?dateRif={date}&tipo={tipo}")
    List<NodeDto> getAlberoPerEntitaOrganizzativa(@Param("id") long id, @Param("date") LocalDate date, @Param("tipo") Long tipo);

    @RequestLine("GET /ace/v1/gerarchia/{id}")
    GerarchiaWebDto getGerarchiaById(@Param("id") long id);

    @RequestLine("GET /ace/v1/boss/struttura/responsabile?username={username}")
    BossDto findResponsabileStruttura(@Param("username") String username);

    @RequestLine("GET /ace/v1/boss/struttura/responsabile?username={username}&dateRif={dateRif}")
    BossDto findResponsabileStruttura(@Param("username") String username, @Param("dateRif") LocalDate dateRif);

    @RequestLine("GET /ace/v1/boss/struttura/responsabile?username={username}&dateRif={dateRif}&tipoAppartenenza={tipoAppartenenza")
    BossDto findResponsabileStruttura(@Param("username") String username, @Param("dateRif") LocalDate dateRif, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);

    @RequestLine("GET /ace/v1/boss/struttura/responsabile?username={username}&tipoAppartenenza={tipoAppartenenza}")
    BossDto findResponsabileStruttura(@Param("username") String username, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);

    @RequestLine("GET /ace/v1/boss/struttura/responsabile?username={username}&siglaRuolo={siglaRuolo}")
    BossDto findResponsabileStruttura(@Param("username") String username, @Param("siglaRuolo") String siglaRuolo);

    @RequestLine("GET /ace/v1/boss/struttura/responsabile?username={username}&siglaRuolo={siglaRuolo}&dateRif={dateRif}")
    BossDto findResponsabileStruttura(@Param("username") String username, @Param("siglaRuolo") String siglaRuolo, @Param("dateRif") LocalDate dateRif);

    @RequestLine("GET /ace/v1/boss/struttura/responsabile?username={username}&siglaRuolo={siglaRuolo}&dateRif={dateRif}&tipoAppartenenza={tipoAppartenenza}")
    BossDto findResponsabileStruttura(@Param("username") String username, @Param("siglaRuolo") String siglaRuolo, @Param("dateRif") LocalDate dateRif, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);

    @RequestLine("GET /ace/v1/boss/struttura/responsabile/bycodicesede?codiceSede={codiceSede}&siglaRuolo={siglaRuolo}&dateRif={dateRif}")
    BossDto findResponsabileStrutturaByCodiceSede(@Param("codiceSede") String codiceSede, @Param("siglaRuolo") String siglaRuolo, @Param("dateRif") LocalDate dateRif);

    @RequestLine("GET /ace/v1/boss/utente/responsabile?username={username}")
    BossDto findResponsabileUtente(@Param("username") String username);

    @RequestLine("GET /ace/v1/boss/utente/responsabile?username={username}&dateRif={dateRif}")
    BossDto findResponsabileUtente(@Param("username") String username, @Param("dateRif") LocalDate dateRif);

    @RequestLine("GET /ace/v1/boss/utente/responsabile?username={username}&dateRif={dateRif}&tipoAppartenenza={tipoAppartenenza")
    BossDto findResponsabileUtente(@Param("username") String username, @Param("dateRif") LocalDate dateRif, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);

    @RequestLine("GET /ace/v1/boss/utente/responsabile?username={username}&tipoAppartenenza={tipoAppartenenza}")
    BossDto findResponsabileUtente(@Param("username") String username, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);

    @RequestLine("GET /ace/v1/boss/utente/responsabile?username={username}&siglaRuolo={siglaRuolo}")
    BossDto findResponsabileUtente(@Param("username") String username, @Param("siglaRuolo") String siglaRuolo);

    @RequestLine("GET /ace/v1/boss/utente/responsabile?username={username}&siglaRuolo={siglaRuolo}&dateRif={dateRif}")
    BossDto findResponsabileUtente(@Param("username") String username, @Param("siglaRuolo") String siglaRuolo, @Param("dateRif") LocalDate dateRif);

    @RequestLine("GET /ace/v1/boss/utente/responsabile?username={username}&siglaRuolo={siglaRuolo}&dateRif={dateRif}&tipoAppartenenza={tipoAppartenenza}")
    BossDto findResponsabileUtente(@Param("username") String username, @Param("siglaRuolo") String siglaRuolo, @Param("dateRif") LocalDate dateRif, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);

    @RequestLine("GET /ace/v1/personaentitaorganizzativa/istituto/utenti?cdsuo={cdsuo}&dateRif={dateRif}&tipoAppartenenza={tipoAppartenenza}")
    List<SimpleUtenteWebDto> findUtentiIstituto(@Param("cdsuo") String cdsuo, @Param("dateRif") LocalDate dateRif, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);

    @RequestLine("GET /ace/v1/personaentitaorganizzativa/cdsuo/utenti?cdsuo={cdsuo}&dateRif={dateRif}&tipoAppartenenza={tipoAppartenenza}")
    List<SimpleUtenteWebDto> findUtentiCdsuo(@Param("cdsuo") String cdsuo, @Param("dateRif") LocalDate dateRif, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);

    @RequestLine("GET /ace/v1/personaentitaorganizzativa/cdsuo/utenti/cessati?cdsuo={cdsuo}&dateRif={dateRif}&tipoAppartenenza={tipoAppartenenza}")
    List<SimpleUtenteWebDto> findUtentiCessatiCdsuo(@Param("cdsuo") String cdsuo, @Param("dateRif") LocalDate dateRif, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);

    @RequestLine("GET /ace/v1/personaentitaorganizzativa/struttura/entitaorganizzative?username={username}&dateRif={dateRif}&tipoAppartenenza={tipoAppartenenza}")
    List<SimpleEntitaOrganizzativaWebDto> findEntitaOrganizzativeStruttura(@Param("username") String username, @Param("dateRif") LocalDate dateRif, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);

    @RequestLine("GET /ace/v1/migrazione/ruoloutente/byduva?dataFrom={dataFrom}&siglaContesto={siglaContesto}")
    List<SimpleRuoloUtenteMigraWebDto> findRuoloUtenteByDuva(@Param("dataFrom") LocalDate dataFrom, @Param("siglaContesto") String siglaContesto);

    @RequestLine("GET /ace/v1/migrazione/personaid/{id}")
    String getPersonaId(@Param("id") Integer matricola);

    @RequestLine("GET /ace/v1/migrazione/personaid/codicefiscale/{id}")
    String getPersonaId(@Param("id") String codfis);

    @RequestLine("GET /ace/v1/migrazione/sedeid/{id}")
    String getSedeIdByIdNsip(@Param("id") String idnsip);

    @RequestLine("GET /ace/v1/migrazione/sedeid/cdsuo/{id}")
    String getSedeIdByCdsUo(@Param("id") String cdsuo);

    /*
     * GESTIONE UTENTE
     * /ace/v1/utente
     */
    @RequestLine("GET /ace/v1/utente/{id}")
    UtenteWebDto getUtente(@Param("id") int id);

    @RequestLine("GET /ace/v1/utente/{username}")
    UtenteWebDto getUtente(@Param("username") String username);

    @RequestLine("PUT /ace/v1/utente/update")
    UtenteWebDto updateUtente(UtenteDto x);

    @RequestLine("PATCH /ace/v1/utente/patch/{id}")
    UtenteDto patchUtente(@Param("id") int id, Map<String, ?> map);

    @RequestLine("POST /ace/v1/utente/create")
    UtenteWebDto createUtente(UtenteDto x);

    @RequestLine("DELETE /ace/v1/utente/delete/{id}")
    void deleteUtente(@Param("id") int id);

    @RequestLine("GET /siper/v1/dipendente/{matricola}")
    DipendenteDto getDipendente(@Param("matricola") Integer var1);

}