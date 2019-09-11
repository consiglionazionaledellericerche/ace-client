package it.cnr.si.service;

import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.scritture.EntitaOrganizzativaDto;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class getParentTest {

    private static final Logger log = LoggerFactory.getLogger(getParentTest.class);

    @Autowired
    private AceService aceService;

    @Test
    public void getParentOfSISINFO() {
        EntitaOrganizzativaDto parent = aceService.getParent(2216);
        Assert.assertEquals(parent.getId(), Integer.valueOf(1390));
    }

    @Test
    public void getUfficioBySede() {
        EntitaOrganizzativaDto parent = aceService.getParent(34421);
        Assert.assertEquals(parent.getId(), Integer.valueOf(2216));
    }

    @Test
    public void getIstitutoBySede() {
        EntitaOrganizzativaDto parent = aceService.getParent(1274);
        Assert.assertEquals(parent.getId(), Integer.valueOf(34328));
        log.info("{}", parent);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getParentDiRootThrowsIllegalArgumentException() {
        EntitaOrganizzativaDto parent = aceService.getParent(1390);
    }
}
