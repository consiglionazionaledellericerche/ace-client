package it.cnr.si.service;

import it.cnr.si.TestAceClientApp;
import it.cnr.si.service.dto.anagrafica.base.NodeDto;
import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;

import java.util.*;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = TestAceClientApp.class)
@JsonTest
public class getGerarchiaIstitutiTest {

    private static final Logger log = LoggerFactory.getLogger(getGerarchiaIstitutiTest.class);
    @Autowired
    private AceService aceService;

    @Test
    public void testGetGerarachiaIstituti() {


        PersonaWebDto personaWebDto = aceService.personaByUsername("marcinireneusz.trycz");
        assertEquals("15502", personaWebDto.getMatricola());

        List<NodeDto> istituti = aceService.getGerarchiaIstituti();

        // esempio di output degli istituti e figli
        istituti.forEach(istituto -> {
            log.info("{}", format(istituto.entitaOrganizzativa));
            istituto.children.forEach(figlio -> {
                log.info("  * {}", format(figlio.entitaOrganizzativa));
            });
        });

    }

    private static String format(EntitaOrganizzativaWebDto dto) {
        return String.format("[%s, %s, %s, %s]", dto.getIdnsip(), dto.getDenominazione(),
                dto.getIndirizzoPrincipale(), dto.getTipo().getDescr());
    }
}
