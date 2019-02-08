package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.RuoloBaseCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RuoloPersonaDto extends RuoloBaseCommonDto {

  private Integer persona;
  private Integer entitaOrganizzativa;
  private Integer ruolo;
  private Integer delegante;

}
