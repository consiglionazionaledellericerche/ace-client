package it.cnr.si.service;

import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.scritture.BossDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleRuoloUtenteMigraWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleUtenteWebDto;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.Assert;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class RuoloUtenteTest {

    private static final Logger log = LoggerFactory.getLogger(RuoloUtenteTest.class);

    @Autowired
    private AceService aceService;

    @Test
    public void testGetUtentiInRuoloEo() {
        List<String> utentiInRuoloCnr = aceService.getUtentiInRuoloEo("direttore", 34534)
                .stream()
                .map(SimpleUtenteWebDto::getUsername)
                .collect(Collectors.toList());

        log.info("Utenti nel ruolo: {}", utentiInRuoloCnr);

        Assert.notEmpty(utentiInRuoloCnr);
    }

    @Test
    public void testFindRuoloUtenteByDuva() {
        List<SimpleRuoloUtenteMigraWebDto> result = aceService.findRuoloUtenteByDuva(LocalDate.now(), null)
                .stream()
                .collect(Collectors.toList());

        Assert.isTrue(result.isEmpty(), "Lista non vuota.");
    }
}