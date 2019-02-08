package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.base.BaseDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UtenteWebDto extends BaseDto {

  private String username;
  private String email;
  private PersonaWebDto persona;
  private boolean inattivo;

}
