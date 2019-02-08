package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.common.TipoEoAttributoValoreCommonDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoEntitaOrganizzativaAttributoDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TipoEntitaOrganizzativaAttributoValoreWebDto extends TipoEoAttributoValoreCommonDto {

  private TipoEntitaOrganizzativaAttributoDto attributo;

}
