package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.TipoEoAttributoValoreCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TipoEntitaOrganizzativaAttributoValoreDto extends TipoEoAttributoValoreCommonDto {

  private Integer attributo;
}
