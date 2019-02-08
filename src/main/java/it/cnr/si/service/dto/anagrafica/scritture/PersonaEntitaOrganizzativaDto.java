package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.PersonaEoCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonaEntitaOrganizzativaDto extends PersonaEoCommonDto {

  private Integer persona;
  private Integer entitaOrganizzativa;

}
