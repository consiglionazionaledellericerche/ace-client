package it.cnr.si.service.dto.anagrafica.simpleweb;

import it.cnr.si.service.dto.anagrafica.base.SimpleDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SimplePersonaWebDto implements SimpleDto {

  private Integer id;

  private String nome;

  private String cognome;

  private String codiceFiscale;

  private Integer matricola;

}
