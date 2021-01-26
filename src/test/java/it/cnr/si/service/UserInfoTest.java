package it.cnr.si.service;

import feign.FeignException;
import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.UserInfoDto;
import it.cnr.si.service.dto.anagrafica.base.PageDto;
import it.cnr.si.service.dto.anagrafica.base.Select2Dto;
import it.cnr.si.service.dto.anagrafica.base.Select2Item;
import it.cnr.si.service.dto.anagrafica.letture.PersonaWebDto;
import it.cnr.si.service.dto.anagrafica.scritture.UtenteDto;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.Assert;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class UserInfoTest {

    @Autowired
    private SiperService siperService;

    @Test
    public void testUserInfo() {

        String username = "roberta.angelini";

        UserInfoDto userInfoDto = null;
        try {
            userInfoDto = siperService.getUserInfoByUsername(username);
        } catch (FeignException e) {
            assertTrue( e.getMessage().contains("[403 Forbidden] during [GET]"));
        }

        Assert.isNull( userInfoDto, "Lo user " + username + " esiste.");
    }

    @Test
    public void testUserInfoError() {
        String username = "pinco.pallino";
        UserInfoDto userInfoDto = null;
        try {
            userInfoDto = siperService.getUserInfoByUsername(username);
        } catch (FeignException e) {
            assertTrue( e.getMessage().contains("[404 Not Found] during [GET]"));
        }
        Assert.isNull(userInfoDto, "Lo user " + username + " esiste.");
    }

    @Test
    public void testUserInfoError2() {
        String username = "app.missioni";

        UserInfoDto userInfoDto = null;
        try {
            userInfoDto = siperService.getUserInfoByUsername(username);
        } catch (FeignException e) {
            assertTrue( e.getMessage().contains("[403 Forbidden] during [GET]"));
        }

        Assert.isNull( userInfoDto, "Lo user " + username + " esiste.");
    }

}
