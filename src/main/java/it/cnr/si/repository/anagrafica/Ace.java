package it.cnr.si.repository.anagrafica;

import feign.Headers;
import feign.Param;
import feign.QueryMap;
import feign.RequestLine;
import feign.Response;
import it.cnr.si.service.dto.anagrafica.base.NodeDto;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.base.Select2Dto;
import it.cnr.si.service.dto.anagrafica.enums.TipoAppartenenza;
import it.cnr.si.service.dto.anagrafica.letture.*;
import it.cnr.si.service.dto.anagrafica.scritture.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.RequestParam;

@Headers({"Content-Type: application/json"})
public interface Ace {

  @RequestLine("GET /ace/v1/persona/{id}")
  PersonaWebDto personaById(@Param("id") int id);

  @RequestLine("GET /ace/v1/persona/{username}")
  PersonaWebDto personaByUsername(@Param("username") String username);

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

  @RequestLine("GET /ace/v1/ruolo/ruoliattivi/{username}")
  List<RuoloWebDto> ruoliAttivi(@Param("username") String username);

  @RequestLine("GET /ace/v1/ruolo/ruoliattivi/eo/{username}")
  List<BossDto> ruoliEoAttivi(@Param("username") String username);

  @RequestLine("GET /ace/v1/entitaorganizzativa")
  PageDto<EntitaOrganizzativaWebDto> entitaOrganizzativaFind(@QueryMap Map<String, ?> query);

  @RequestLine("GET /ace/v1/ruoloutente/persona/{username}")
  ArrayList<RuoloUtenteWebDto> ruoloUtente(@Param("username") String username);

  @RequestLine("GET /ace/v1/utente/{username}")
  UtenteDto getUtente(@Param("username") Integer username);
  
  @RequestLine("GET /ace/v1/utente/{username}")
  UtenteDto getUtente(@Param("username") String username);

  @RequestLine("GET /ace/v1/utente")
  PageDto<UtenteDto> getUtenti(@QueryMap Map<String, ?> query);

  @RequestLine("GET /ace/v1/ruolopersona/persone/{idRuolo}/{idEo}")
  ArrayList<PersonaWebDto> utentiInRuoloEo(@Param("idRuolo") int idRuolo, @Param("idEo") int idEo);

  // TODO questo metodo lavora sulla url ruolopersona, ma restituisce RuoloUtente e non RuoloPersona
  @RequestLine("GET /ace/v1/ruolopersona")
  PageDto<RuoloUtenteWebDto> ruoloPersonaFind(@QueryMap Map<String, ?> query);

  @RequestLine("GET /ace/v1/ruolo/{sigla}")
  RuoloWebDto ruoloBySigla(@Param("sigla") String sigla);

  @RequestLine("GET /ace/v1/entitaorganizzativa/{id}")
  EntitaOrganizzativaWebDto entitaOrganizzativaById(@Param("id") int id);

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

  @RequestLine("GET /ace/v1/personaentitaorganizzativa/istituto/persone?cdsuo={cdsuo}&dateRif={dateRif}&tipoAppartenenza={tipoAppartenenza}")
  BossDto findPersoneIstituto(@Param("cdsuo") String cdsuo, @Param("dateRif") LocalDate dateRif, @Param("tipoAppartenenza") TipoAppartenenza tipoAppartenenza);
}
