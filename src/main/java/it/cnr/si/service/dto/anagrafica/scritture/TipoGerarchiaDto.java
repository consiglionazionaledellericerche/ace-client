package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.MutableDto;
import it.cnr.si.service.dto.anagrafica.enums.CategoriaGerarchia;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TipoGerarchiaDto extends MutableDto {

  private String descr;
  private String sigla;
  private CategoriaGerarchia categoria;
  private Integer[] tipiEntitaOrganizzativa = {};
  /**
   * indica il numero di rami gerarchia che utilizzano questo tipo.
   */
  private Integer utilizzo;

}
