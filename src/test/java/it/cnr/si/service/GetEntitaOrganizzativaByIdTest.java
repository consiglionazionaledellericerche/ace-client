package it.cnr.si.service;

import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleEntitaOrganizzativaWebDto;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.Assert;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class GetEntitaOrganizzativaByIdTest {

    @Autowired
    private AceService aceService;

    @Test
    public void getEOTest() {
        Assert.notNull(aceService.entitaOrganizzativaById(2216));
    }

    @Test
    public void foo() {
        List<SimpleEntitaOrganizzativaWebDto> listaDipartimenti = aceService.getListaDipartimenti();
        Assert.notNull(listaDipartimenti);
    }
}
