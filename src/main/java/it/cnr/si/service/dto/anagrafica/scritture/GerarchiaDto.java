package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.GerarchiaCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GerarchiaDto extends GerarchiaCommonDto {

  private Integer padre;
  private Integer figlio;
  private Integer tipo;

}
