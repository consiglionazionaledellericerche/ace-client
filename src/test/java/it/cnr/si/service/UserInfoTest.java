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

import java.util.Optional;

import static org.junit.Assert.assertTrue;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class UserInfoTest {

    @Autowired
    private AceService aceService;

    @Test
    public void testUserInfo() {

        String username = "valerio.lembo";

        UserInfoDto userInfoDto = aceService.getUserInfoDto(username);

        assertTrue(userInfoDto.getCognome().equals("LEMBO"));
        assertTrue(userInfoDto.getNome().equals("VALERIO"));
        assertTrue(userInfoDto.getTelefono_comunicazioni().equals("333/8693419"));

    }

    @Test
    public void testUserInfoError() {
        String username = "pinco.pallino";
        UserInfoDto userInfoDto = null;
        try {
            userInfoDto = aceService.getUserInfoDto(username);
        } catch (FeignException e) {
            assertTrue(e.getMessage().contains("[404 Not Found] during [GET]"));
        }
        Assert.isNull(userInfoDto, "Lo user " + username + " esiste.");
    }

    @Test
    public void testUserInfoError2() {
        String username = "app.missioni";

        UserInfoDto userInfoDto = aceService.getUserInfoDto(username);

        assertTrue(!Optional.ofNullable(userInfoDto.getCognome()).isPresent());
    }

}
