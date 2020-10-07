package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.common.RuoloCommonDto;
import it.cnr.si.service.dto.anagrafica.enums.TipoRuolo;
import it.cnr.si.service.dto.anagrafica.scritture.TipoEntitaOrganizzativaDto;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class RuoloWebDto extends RuoloCommonDto {

  private TipoRuolo tipoRuolo;
  private Set<RuoloWebDto> figli;
  private ContestoWebDto contesto;
  private Set<TipoEntitaOrganizzativaDto> tipiEntitaOrganizzativa;

}
