package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.common.CategoriaTipiEoCommonDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoEntitaOrganizzativaDto;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class CategoriaTipiEoWebDto extends CategoriaTipiEoCommonDto {

  private Set<TipoEntitaOrganizzativaDto> tipi;

}
