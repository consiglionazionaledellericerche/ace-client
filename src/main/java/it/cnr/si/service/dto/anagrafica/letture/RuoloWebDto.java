package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.common.RuoloCommonDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoEntitaOrganizzativaDto;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class RuoloWebDto extends RuoloCommonDto {

  private Set<RuoloWebDto> figli;
  private Set<ContestoWebDto> contesti;
  private Set<TipoEntitaOrganizzativaDto> tipiEntitaOrganizzativa;

}
