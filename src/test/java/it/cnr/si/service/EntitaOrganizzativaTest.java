package it.cnr.si.service;

import it.cnr.si.AceClientConfiguration;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.Assert;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class EntitaOrganizzativaTest {

    @Autowired
    private AceService aceService;

    @Test
    public void getTipiGerarchiaAppartenenzaTest() {
        Assert.notNull(aceService.tipiGerarchiaAppartenenza(2216));
    }
}
