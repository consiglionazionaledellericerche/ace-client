package it.cnr.si.service;

import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.GerarchiaWebDto;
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

import java.util.List;
import java.util.stream.Collectors;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class getParentTest {

    private static final Logger log = LoggerFactory.getLogger(getParentTest.class);

    @Autowired
    private AceService aceService;

    @Test
    public void getParentOfSISINFO() {
        List<GerarchiaWebDto> parentsForEo = aceService.getParentsForEo(2216);
        Assert.assertNotEquals(0, parentsForEo);
        parentsForEo = parentsForEo.stream().filter(p -> p.getTipo().getId() == 2).collect(Collectors.toList());
        Assert.assertEquals(parentsForEo.get(0).getPadre().getId(), Integer.valueOf(1390));
    }

    @Test
    public void getUfficioBySede() {
        List<GerarchiaWebDto> parentsForEo = aceService.getParentsForEo(34421);
        parentsForEo = parentsForEo.stream().filter(p -> p.getTipo().getId() == 2).collect(Collectors.toList());

        Assert.assertEquals(parentsForEo.get(0).getPadre().getId(), Integer.valueOf(2216));
    }

    @Test
    public void getIstitutoBySede() {
        List<GerarchiaWebDto> parentsForEo = aceService.getParentsForEo(1274);
        parentsForEo = parentsForEo.stream().filter(p -> p.getTipo().getId() == 1).collect(Collectors.toList());

        Assert.assertEquals(parentsForEo.get(0).getPadre().getId(), Integer.valueOf(34328));
    }

    @Test
    public void getRootHasNoParents() {
        List<GerarchiaWebDto> parentsForEo = aceService.getParentsForEo(1390);
        Assert.assertNull(parentsForEo.get(0).getPadre());
    }
}
