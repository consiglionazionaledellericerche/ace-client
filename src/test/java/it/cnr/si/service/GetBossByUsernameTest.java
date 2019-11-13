package it.cnr.si.service;

import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.scritture.BossDto;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.Assert;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class GetBossByUsernameTest {

	private static final Logger log = LoggerFactory.getLogger(getParentTest.class);

	@Autowired
	private AceService aceService;

	@Test
	public void getbossDirettoreByUsernameTest() {
		String username = "roberta.angelini";
		Integer level = 0;

		BossDto direttore = aceService.bossDirettoreByUsername(username);
		Assert.notNull(direttore, "Lo Username del direttore risulta null");
		log.info("Effettuata la GET /ace/v1/boss/sede/direttore?username={}: {}", username, direttore.getUsername());

		BossDto bossSede = aceService.bossSedeByUsername(username);
		Assert.notNull(bossSede, "Lo Username del bossSede risulta null");
		log.info("Effettuata la GET /ace/v1/boss/sede?username={}: {}", username, bossSede.getUsername());

		BossDto responsabileSede = aceService.bossSedeResponsabileByUsername(username);
		Assert.notNull(responsabileSede, "Lo Username del responsabileSede risulta null");
		log.info("Effettuata la GET /ace/v1/boss/sede/responsabile?{}: {}", username, responsabileSede.getUsername());

		for (level = 0; level < 3; level ++) {
			BossDto bossLivello = aceService.bossLevelByUsername(level, username);
			Assert.notNull(bossLivello, "Lo Username del bossLivello risulta null");
			log.info("Effettuata la GET /ace/v1/boss/utente?level={}&username={}: {}", level, username, bossLivello.getUsername());
		}        
	}
}
