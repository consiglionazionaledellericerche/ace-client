package it.cnr.si.repository.anagrafica;

import feign.*;
import it.cnr.si.service.dto.anagrafica.base.NodeDto;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.letture.*;
import it.cnr.si.service.dto.anagrafica.scritture.PersonaDto;
import it.cnr.si.service.dto.anagrafica.scritture.PersonaEntitaOrganizzativaDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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

    @RequestLine("GET /ace/v1/ruolo/ruoliattivi/{username}")
    List<RuoloWebDto> ruoliAttivi(@Param("username")String username);

    @RequestLine("GET /ace/v1/entitaorganizzativa?data={data}&tipo=1")
    PageDto<EntitaOrganizzativaWebDto> listaIstitutiAttivi(@Param("data")String data);

    @RequestLine("GET /ace/v1/entitaorganizzativa?term={term}&tipo=1")
    PageDto<EntitaOrganizzativaWebDto> findIstitutiByTerm(@Param("term") String term);

    @RequestLine("GET /ace/v1/entitaorganizzativa?term={term}")
    RisultatoRicercaWebDto<EntitaOrganizzativaWebDto> entitaOrganizzativaFind(@Param("term") String term);

    @RequestLine("GET /ace/v1/ruoloutente/persona/{persona}")
    ArrayList<RuoloUtenteWebDto> ruoloUtente(@Param("persona") String persona);

    @RequestLine("GET /ace/v1/ruolopersona/persone/{idRuolo}/{idEo}")
    ArrayList<PersonaWebDto> utentiInRuoloEo(@Param("idRuolo") int idRuolo, @Param("idEo") int idEo);

    @RequestLine("GET /ace/v1/ruolo/{sigla}")
    RuoloWebDto ruoloBySigla(@Param("sigla") String sigla);

    @RequestLine("GET /ace/v1/entitaorganizzativa/{id}")
    EntitaOrganizzativaWebDto entitaOrganizzativaById(@Param("id") int id);

    /**
     * Restituisce l'intero albero di una gerachia alla data richiesta.
     *
     * @param query tipo: int; dateRif: LocalDate;
     * @return L'albero della gerarchia richiesta.
     */
    @RequestLine("GET /ace/v1/gerarchia/tree")
    List<NodeDto> getGerarchia(@QueryMap Map<String, ?> query);

}
