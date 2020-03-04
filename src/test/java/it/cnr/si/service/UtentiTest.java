package it.cnr.si.service;

import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.scritture.UtenteDto;
import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class UtentiTest {

    @Autowired
    private AceService aceService;

    @Test
    public void testSearchUtenti() {

        Map<String, Object> params = new HashMap<>();
        params.put("username", "app.s");

        PageDto<UtenteDto> utenteDtoPageDto = aceService.searchUtenti(params);
        List<UtenteDto> utenti = utenteDtoPageDto.getItems();

        assertNotEquals(0, utenti.size());

        assertTrue( utenti.stream().anyMatch(
                u -> u.getUsername().equals("app.scrivaniadigitale")
        ));
    }
}
