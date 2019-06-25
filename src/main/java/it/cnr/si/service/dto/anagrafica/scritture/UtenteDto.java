package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.BaseDto;
import lombok.Getter;
import lombok.Setter;

/**
 * UtenteDto.
 *
 * @author daniele
 * @since 04/05/18
 */
@Getter
@Setter
public class UtenteDto extends BaseDto {

  private String username;
  private String email;
  private PersonaDto persona;
  private boolean inattivo;

}
