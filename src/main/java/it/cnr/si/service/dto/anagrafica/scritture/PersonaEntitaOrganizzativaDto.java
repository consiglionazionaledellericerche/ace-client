package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.PersonaEoCommonDto;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PersonaEntitaOrganizzativaDto extends PersonaEoCommonDto {

  private Integer persona;
  private Integer entitaOrganizzativa;

}
