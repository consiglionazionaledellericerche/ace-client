package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.RuoloBaseCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RuoloUtenteDto extends RuoloBaseCommonDto {

  private Integer utente;
  private Integer entitaOrganizzativa;
  private Integer ruolo;
  private Integer delegante;

}
