package it.cnr.si.service;

import feign.FeignException;
import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.UserInfoDto;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.Assert;

import static org.junit.Assert.assertTrue;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class UserInfoTest {

    @Autowired
    private SiperService siperService;

    @Test
    public void testUserInfo() {

        String username = "antoniocamachogonzalez";

        UserInfoDto userInfoDto = siperService.getUserInfoByUsername(username);

        assertTrue(userInfoDto.getCognome().equals("ANGELINI"));
        assertTrue(userInfoDto.getNome().equals("ROBERTA"));
        assertTrue(userInfoDto.getTelefono_comunicazioni().equals("0649913433"));

    }

    @Test
    public void testUserInfoError() {
        String username = "pinco.pallino";
        UserInfoDto userInfoDto = null;
        try {
            userInfoDto = siperService.getUserInfoByUsername(username);
        } catch (FeignException e) {
            assertTrue(e.getMessage().contains("[404 Not Found] during [GET]"));
        }
        Assert.isNull(userInfoDto, "Lo user " + username + " esiste.");
    }

    @Test
    public void testUserInfoError2() {
        String username = "app.missioni";

        UserInfoDto userInfoDto = siperService.getUserInfoByUsername(username);

        assertTrue(userInfoDto.getCognome().equals("Missioni"));
    }

}
