package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.MutableDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContestoDto extends MutableDto {

  private String descr;
  private String sigla;

}
