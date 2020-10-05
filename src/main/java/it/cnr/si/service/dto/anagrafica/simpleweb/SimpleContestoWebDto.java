package it.cnr.si.service.dto.anagrafica.simpleweb;

import it.cnr.si.service.dto.anagrafica.base.SimpleDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SimpleContestoWebDto implements SimpleDto {

  private String sigla;

  private String descr;
}
