package it.cnr.si.service;

import it.cnr.si.AceClientConfiguration;
import it.cnr.si.service.dto.anagrafica.enums.TipoAppartenenza;
import it.cnr.si.service.dto.anagrafica.scritture.BossDto;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.Assert;

import java.time.LocalDate;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = AceClientConfiguration.class)
public class GetBossByUsernameTest {

	private static final Logger log = LoggerFactory.getLogger(getParentTest.class);

	@Autowired
	private AceService aceService;

	@Test
	public void getbossDirettoreByUsernameTest() {
		String username = "roberta.angelini";
		TipoAppartenenza tipoAppartenenza = TipoAppartenenza.SEDE;
		LocalDate dateRif = LocalDate.of(2020, 1, 1);
		String ruolo = "responsabile-struttura";
		Integer level = 0;

		BossDto boss = aceService.findResponsabileStruttura(username);
		Assert.notNull(boss, "Lo Username del direttore risulta null");
		log.info("Effettuata la GET /ace/v1/boss/struttura/responsabile?username={}: {}", username, boss.getUtente().getUsername());

		boss = aceService.findResponsabileStruttura(username, dateRif, tipoAppartenenza, ruolo);
		Assert.notNull(boss, "Lo Username del direttore risulta null");
		log.info("Effettuata la GET /ace/v1/boss/struttura/responsabile?username={}: {}", username, boss.getUtente().getUsername());

		boss = aceService.findResponsabileUtente(username);
		Assert.notNull(boss, "Lo Username del direttore risulta null");
		log.info("Effettuata la GET /ace/v1/boss/utente/responsabile?username={}: {}", username, boss.getUtente().getUsername());

		username = "antonio.sessa";
		dateRif = LocalDate.of(2020, 1,1);

		boss = aceService.findResponsabileStruttura(username, dateRif, tipoAppartenenza, ruolo);
		Assert.notNull(boss, "Lo Username del direttore risulta null");
		log.info("Effettuata la GET /ace/v1/boss/struttura/responsabile?username={}: {}", username, boss.getUtente().getUsername());
	}
}
