package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.scritture.PersonaDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonaWebDto extends PersonaDto {

  private EntitaOrganizzativaWebDto sede;

  private EntitaOrganizzativaWebDto lastSede;
}
