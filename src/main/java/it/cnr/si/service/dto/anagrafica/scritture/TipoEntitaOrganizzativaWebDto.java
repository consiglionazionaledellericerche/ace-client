package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.PeriodDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class TipoEntitaOrganizzativaWebDto extends PeriodDto {

  private String descr;
  private String sigla;
  private String colore;
  private List<TipoEntitaOrganizzativaWebDto> categorie;

}
