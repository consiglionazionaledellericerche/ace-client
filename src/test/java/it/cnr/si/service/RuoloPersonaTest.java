package it.cnr.si.service;

import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.RuoloPersonaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.RuoloUtenteWebDto;
import it.cnr.si.service.dto.anagrafica.letture.UtenteWebDto;
import it.cnr.si.service.dto.anagrafica.scritture.BossDto;
import it.cnr.si.service.dto.anagrafica.scritture.PersonaDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleRuoloWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleUtenteWebDto;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.Assert;

import java.util.List;
import java.util.stream.Collectors;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class RuoloPersonaTest {

    private static final Logger log = LoggerFactory.getLogger(RuoloPersonaTest.class);

    @Autowired
    private AceService aceService;

    @Test
    public void testGetUtentiInRuoloCnr() {
        List<String> utentiInRuoloCnr = aceService.getUtentiInRuoloCnr("responsabileFirmaAcquisti")
                .stream()
                .map(BossDto::getUtente)
                .map(SimpleUtenteWebDto::getUsername)
                .collect(Collectors.toList());

        log.info("Utenti nel ruolo: {}", utentiInRuoloCnr);

        Assert.notEmpty(utentiInRuoloCnr);
    }

    @Test
    public void testRuoliEoAttivi() {
        Assert.isTrue(aceService.ruoliEoAttivi("valerio.diego")
                .stream()
                .findAny().isPresent(), "Ruoli not found!");
    }

    @Test
    public void testRuoliUtenteAttivi() {
        List<String> result = aceService.ruoliUtenteAttivi("anna.penna")
                .stream()
                .map(BossDto::getUtente)
                .map(SimpleUtenteWebDto::getUsername)
                .collect(Collectors.toList());

        log.info("Utenti nel ruolo: {}", result);

        Assert.notEmpty(result, "Lista Vuota");
    }

    @Test
    public void testRuoliAttivi() {
        List<String> result = aceService.ruoliAttivi("marco.spasiano")
                .stream()
                .map(SimpleRuoloWebDto::getSigla)
                .collect(Collectors.toList());

        log.info("Ruoli di marco.spasiano: {}", result);

        Assert.notEmpty(result, "Lista Vuota");
    }
}