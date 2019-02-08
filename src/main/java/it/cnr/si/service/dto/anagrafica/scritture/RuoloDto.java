package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.RuoloCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RuoloDto extends RuoloCommonDto {

  private Integer[] contesti = {};
  private Integer[] tipiEntitaOrganizzativa = {};

}
