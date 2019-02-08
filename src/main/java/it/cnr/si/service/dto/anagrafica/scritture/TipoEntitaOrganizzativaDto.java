package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.PeriodDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TipoEntitaOrganizzativaDto extends PeriodDto {

  private String descr;
  private String sigla;
  private String colore;
  private Integer[] categorie = {};

}
