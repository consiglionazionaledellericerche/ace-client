package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.common.EntitaLocaleCommonDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoEntitaLocaleDto;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class EntitaLocaleWebDto extends EntitaLocaleCommonDto {

  private TipoEntitaLocaleDto tipo;
  private Set<IndirizzoEntitaLocaleWebDto> indirizziEntitaLocale;
  private Set<EntitaOrganizzativaWebDto> entitaOrganizzative;

}
