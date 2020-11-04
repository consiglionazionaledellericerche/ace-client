package it.cnr.si.service;

import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.UserInfoDto;
import it.cnr.si.service.dto.anagrafica.base.NodeDto;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.enums.TipiEntitaOrganizzativa;
import it.cnr.si.service.dto.anagrafica.enums.TipiGerarchia;
import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDtoForGerarchia;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleEntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimplePersonaWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleUtenteWebDto;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.Assert.assertEquals;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
@JsonTest
public class getGerarchiaIstitutiTest {

    private static final Logger log = LoggerFactory.getLogger(getGerarchiaIstitutiTest.class);
    @Autowired
    private AceService aceService;

    @Test
    public void testVari() {

        // Esempio di GET
        PersonaWebDto persona1 = aceService.personaById(18295);
        log.info("Effettuata la GET /ace/v1/persona/{}: {}", persona1.getId(), persona1);

        SimpleUtenteWebDto persona2 = aceService.getUtente("daniele.murgia");
        log.info("Effettuata la GET /ace/v1/persona/{}: {}", persona2.getUsername(), persona2);

        // Lista Persone paginata
        Map<String, Object> queryParams = new HashMap<>();
        queryParams.putIfAbsent("page", 0); // prima pagina
        queryParams.putIfAbsent("offset", 10); // 10 elementi per pagina

        PageDto<PersonaWebDto> persone = aceService.getPersone(queryParams);

        log.info("Effettuata la GET /ace/v1/persona?page={}&offset={}: {}", queryParams.get("page"),
                queryParams.get("offset"), persone);

        queryParams.clear();
        queryParams.putIfAbsent("cognome", "MURGIA"); // prima pagina

        List<PersonaWebDto> personeWithFind = aceService.find(queryParams);

        log.info("Effettuata la GET /ace/v1/persona/find?cognome=MURGIA: {}", personeWithFind);

        // Esempio di POST
//        PersonaDto mariorossi = new PersonaDto();
//        mariorossi.setNome("Mario");
//        mariorossi.setCognome("Rossi");
//        mariorossi.setCodiceFiscale("MRRRSS85A09E004O");
//        mariorossi.setDataCessazione(LocalDate.of(2018, 12, 12));
//        mariorossi.setDataNascita(LocalDate.of(1960, 1, 1));
//        mariorossi.setSesso("M");
//        mariorossi.setMatricola(12345);
//        mariorossi.setUsername("mario.rossi");
//        mariorossi.setTipoContratto(TipoContratto.TEMPO_INDETERMINATO);
//
//        // La risposta contiene l'id assegnato dal server
//        PersonaWebDto personaSalvata = ace.savePersona(mariorossi);
//        log.info("Effettuata la POST /ace/v1/persona/save: {}", personaSalvata);
//
//        mariorossi.setDataNascita(LocalDate.of(1950, 8, 8));

        // PUT Modifica persona
//        PersonaWebDto modificato = ace.updatePersona(mariorossi);
//
//        log.info("Effettuata la PUT /ace/v1/persona/save: {}", modificato);

        // DELETE Persona
//        Response deleted = ace.deletePersona(modificato.getId());
//
//        log.info("Effettuata la DELETE /ace/v1/persona/delete/{}: {}", modificato.getId(),
//                deleted.status());
//
//        PersonaEntitaOrganizzativaWebDto peo = ace
//                .personaEntitaOrganizzativaById(60712);
//
//        log.info("Effettuata la GET /ace/v1/personaentitaorganizzativa/60712: {}", peo);
//
//        // Essendo input e output diversi l'oggetto va convertito
//        PersonaEntitaOrganizzativaDto peoConverted = peo.toInputDto();
//
//        // Rimuovo il tipo di appartenenza
//        peoConverted.setTipoAppartenenza(null);
//
//
//        PersonaEntitaOrganizzativaWebDto peoUpdated = ace
//                .updatePersonaEntitaOrganizzativa(peoConverted);
//
//        log.info("Effettuata la PUT /ace/v1/personaentitaorganizzativa/update: {}",  peoUpdated);
//
//        PersonaEntitaOrganizzativaDto peoUpdatedConverted = peoUpdated.toInputDto();
//
//        // Reimposto il tipo di appartenenza
//        peoUpdatedConverted.setTipoAppartenenza(TipoAppartenenza.AFFERENZA_UO);
//
//        peoUpdated = ace.updatePersonaEntitaOrganizzativa(peoUpdatedConverted);
//
//        log.info("Effettuata la PUT /ace/v1/personaentitaorganizzativa/update: {}",  peoUpdated);


    }

    @Test
    public void getPersona() {
        SimplePersonaWebDto personaWebDto = aceService.getPersonaByUsername("marcinireneusz.trycz");
        assertEquals(new Integer(15502), personaWebDto.getMatricola());
    }

    @Test
    public void testGetGerarchiaIstituti() {

        List<NodeDto> istituti = aceService.getGerarchiaIstituti();

        // esempio di output degli istituti e figli
        istituti.forEach(istituto -> {
            log.info("{}", format(istituto.entitaOrganizzativa));
            istituto.children.forEach(figlio -> {
                log.info("  * {}", format(figlio.entitaOrganizzativa));
            });
        });

    }

    @Test
    public void testGetSedePrincipaleDiUnIstituto() {

        List<NodeDto> roots = aceService.getGerarchiaScientifica();

        NodeDto istituto = roots.stream().filter(el->el.entitaOrganizzativa.getSigla().equals("DISBA")).findFirst().get().getChildren().get(3);

        Optional<NodeDto> first = istituto.getChildren()
                .stream()
                .filter(nodeDto -> nodeDto.entitaOrganizzativa.getTipo().getDescr().equals(TipiEntitaOrganizzativa.SEDE_PRINCIPALE_ISTITUTO.getDescr()))
                .findFirst();


        log.info("{}", format(first.get().entitaOrganizzativa));

    }

    @Test
    public void testGetGerarchiaUffici() {

        List<NodeDto> sedi = aceService.getGerarchiaUffici();

        // esempio di output degli istituti e figli
        sedi.forEach(sede -> {
            log.info("{}", format(sede.entitaOrganizzativa));
            sede.children.forEach(figlio -> {
                log.info("  * {}", format(figlio.entitaOrganizzativa));
            });
        });

    }

    @Test
    public void testGetGerarchiaScientifica() {

        List<NodeDto> sedi = aceService.getGerarchiaScientifica();

        // esempio di output degli istituti e figli
        sedi.forEach(sede -> {
            log.info("{}", format(sede.entitaOrganizzativa));
            sede.children.forEach(figlio -> {
                log.info("  * {}", format(figlio.entitaOrganizzativa));
            });
        });

    }

    @Test
    public void getAllEntitaOrganizzativeTree() {
        List<SimpleEntitaOrganizzativaWebDto> sedi = aceService.getAllEntitaOrganizzativeTree(TipiGerarchia.STRUTTURA_SCIENTIFICA, null);
        sedi.stream().forEach(sede->log.info("{}", sede.getId()));

    }

    private static String format(EntitaOrganizzativaWebDtoForGerarchia dto) {
        return String.format("[%s, %s, %s, %s]", dto.getIdnsip(), dto.getDenominazione(),
                dto.getIndirizzoPrincipale(), dto.getTipo().getDescr());
    }
}
