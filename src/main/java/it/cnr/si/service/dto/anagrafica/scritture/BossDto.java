package it.cnr.si.service.dto.anagrafica.scritture;

import java.time.LocalDate;
import java.util.List;

import it.cnr.si.service.dto.anagrafica.common.RuoloBaseCommonDto;
import it.cnr.si.service.dto.anagrafica.letture.RuoloWebDto;
import it.cnr.si.service.dto.anagrafica.letture.UtenteWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleEntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleRuoloWebDto;
import it.cnr.si.service.dto.anagrafica.simpleweb.SimpleUtenteWebDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BossDto extends RuoloBaseCommonDto {
	private SimpleUtenteWebDto utente;
	private SimpleRuoloWebDto ruolo;
	private SimpleEntitaOrganizzativaWebDto entitaOrganizzativa;
}

