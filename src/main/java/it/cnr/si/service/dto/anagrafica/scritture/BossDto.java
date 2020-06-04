package it.cnr.si.service.dto.anagrafica.scritture;

import java.time.LocalDate;

import it.cnr.si.service.dto.anagrafica.common.RuoloBaseCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BossDto extends RuoloBaseCommonDto {

	private Integer idRuolo;
	private Integer idRuoloUtente;
	private Integer idUtente;
	private Integer idEntitaOrganizzativa;
	private String nome;
	private String cognome;
	private String username;
	private String email;
	private String denominazioneEO;
	private String siglaEO;
	private String siglaTipoEO;
	private String siglaRuolo;
	private String descrRuolo;
}

