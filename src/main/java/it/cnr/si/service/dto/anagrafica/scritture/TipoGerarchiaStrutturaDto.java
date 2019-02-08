package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.TipoGerarchiaStrutturaCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TipoGerarchiaStrutturaDto extends TipoGerarchiaStrutturaCommonDto {

  private Integer tipoGerarchia;
  private Integer padre;
  private Integer figlio;

}
