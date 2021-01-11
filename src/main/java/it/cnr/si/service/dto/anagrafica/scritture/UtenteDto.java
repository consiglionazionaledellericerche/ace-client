package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.BaseDto;
import it.cnr.si.service.dto.anagrafica.base.MutableDto;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * UtenteDto.
 *
 * @author daniele
 * @since 04/05/18
 */
@Getter
@Setter
@ToString
public class UtenteDto extends MutableDto {

  private String username;
  private String email;
  private Integer persona;
  private boolean inattivo;

}
