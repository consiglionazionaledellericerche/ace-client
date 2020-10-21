package it.cnr.si.service.dto.anagrafica.simpleweb;

import it.cnr.si.service.dto.anagrafica.base.SimpleDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SimpleUtenteWebDto implements SimpleDto {

  private Integer id;

  private String username;

  private String email;

  private SimplePersonaWebDto persona;

}
