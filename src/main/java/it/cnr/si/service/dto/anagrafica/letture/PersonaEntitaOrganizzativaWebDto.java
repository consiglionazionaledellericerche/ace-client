package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.common.PersonaEoCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonaEntitaOrganizzativaWebDto extends PersonaEoCommonDto {

  private PersonaWebDto persona;
  private EntitaOrganizzativaWebDto entitaOrganizzativa;

}
