package it.cnr.si.service;

import feign.FeignException;
import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.base.Select2Dto;
import it.cnr.si.service.dto.anagrafica.base.Select2Item;
import it.cnr.si.service.dto.anagrafica.enums.TipoAppartenenza;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import it.cnr.si.service.dto.anagrafica.scritture.BossDto;
import it.cnr.si.service.dto.anagrafica.scritture.PersonaDto;
import it.cnr.si.service.dto.anagrafica.scritture.UtenteDto;
import static org.junit.Assert.*;

import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleEntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleUtenteWebDto;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class UtentiTest {

    @Autowired
    private AceService aceService;

    @Test
    public void testSearchUtenti() {

        Map<String, Object> params = new HashMap<>();
        params.put("username", "app.s");

        List<SimpleUtenteWebDto> utenteDtoList = aceService.searchUtenti(params);
        assertNotEquals(0, utenteDtoList.size());

        assertTrue( utenteDtoList.stream().anyMatch(
                u -> u.getUsername().equals("app.scrivaniadigitale")
        ));
    }

    @Test
    public void testSelectUtenti() {

        final Select2Dto<PersonaWebDto> persons = aceService.selectPerson("spas");

        assertNotEquals(0, persons.results.size());

        assertTrue( persons.results
                .stream()
                .map(Select2Item::getEntity)
                .filter(PersonaWebDto.class::isInstance)
                .map(PersonaWebDto.class::cast)
                .anyMatch(u -> {
                    return Optional.ofNullable(u.getCognome()).map(String::toLowerCase).filter(s -> s.equals("spasiano")).isPresent();
                }
        ));
    }

    @Test
    public void testFindUtentiIstituto() {
        try {
            aceService.findUtentiIstituto("ASR108", null, null);
        } catch (FeignException e) {
            assertTrue( e.getMessage().contains("L'entita'' organizzativa (idnsip: 641102) non appartiene alla struttura scientifica in data"));
        }

        List<SimpleUtenteWebDto> result = aceService.findUtentiIstituto("012000", null, null);

        assertTrue( !result.isEmpty());

        result = aceService.findUtentiIstituto("068000", LocalDate.now(), TipoAppartenenza.AFFERENZA_UO);

        assertTrue( !result.isEmpty());
    }

    @Test
    public void testFindUtentiCdsuo() {
        try {
            aceService.findUtentiCdsuo("ASR108", null, null);
        } catch (FeignException e) {
            assertTrue( e.getMessage().contains("L'entita'' organizzativa non appartiene alla struttura scientifica in data 2020-10-30"));
        }

        List<SimpleUtenteWebDto> result = aceService.findUtentiCdsuo("012000", null, null);

        assertTrue( !result.isEmpty());
    }

    @Test
    public void testFindEntitaOrganizzativeStruttura() {
        try {
            aceService.findEntitaOrganizzativeStruttura("raffaele.pagano", LocalDate.now(), TipoAppartenenza.SEDE);
        } catch (FeignException e) {
            assertTrue( e.getMessage().contains("L'entita'' organizzativa non appartiene alla struttura scientifica in data 2020-10-30"));
        }

        List<SimpleEntitaOrganizzativaWebDto> result = aceService.findEntitaOrganizzativeStruttura("raffaele.pagano", LocalDate.now(), null);

        assertTrue( !result.isEmpty());
    }
}
