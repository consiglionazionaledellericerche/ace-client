package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.RuoloCommonDto;
import it.cnr.si.service.dto.anagrafica.enums.TipoRuolo;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RuoloDto extends RuoloCommonDto {

  private Integer contesto;
  private Integer[] tipiEntitaOrganizzativa = {};
  private TipoRuolo tipoRuolo;

}
