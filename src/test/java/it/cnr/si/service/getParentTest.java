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
    public static final int ID_SISINFO = 34534;
    public static final int ID_PARENT_SISINFO = 34546;
    public static final int ID_SEDE_ERCOLANO = 34538;
    public static final int ID_AMMINISTRAZIONE_CENTRALE = 34617;
    public static final int ID_ISAFOM_ERCOLANO = 1499;
    public static final int ID_ISAFOM = 34346;

    @Autowired
    private AceService aceService;

    @Test
    public void getParentOfSISINFO() {
        List<GerarchiaWebDto> parentsForEo = aceService.getParentsForEo(ID_SISINFO);
        Assert.assertNotEquals(0, parentsForEo);
        parentsForEo = parentsForEo.stream().filter(p -> p.getTipo().getId() == 2).collect(Collectors.toList());
        Assert.assertEquals(parentsForEo.get(0).getPadre().getId(), Integer.valueOf(ID_PARENT_SISINFO));
    }

    @Test
    public void getUfficioBySede() {
        List<GerarchiaWebDto> parentsForEo = aceService.getParentsForEo(ID_SEDE_ERCOLANO);
        parentsForEo = parentsForEo.stream().filter(p -> p.getTipo().getId() == 2).collect(Collectors.toList());

        Assert.assertEquals(parentsForEo.get(0).getPadre().getId(), Integer.valueOf(ID_SISINFO));
    }

    @Test
    public void getIstitutoBySede() {
        List<GerarchiaWebDto> parentsForEo = aceService.getParentsForEo(ID_ISAFOM_ERCOLANO);
        parentsForEo = parentsForEo.stream().filter(p -> p.getTipo().getId() == 1).collect(Collectors.toList());

        Assert.assertEquals(parentsForEo.get(0).getPadre().getId(), Integer.valueOf(ID_ISAFOM));
    }

    @Test
    public void getRootHasNoParents() {
        List<GerarchiaWebDto> parentsForEo = aceService.getParentsForEo(ID_AMMINISTRAZIONE_CENTRALE);
        Assert.assertNull(parentsForEo.get(0).getPadre());
    }
}
