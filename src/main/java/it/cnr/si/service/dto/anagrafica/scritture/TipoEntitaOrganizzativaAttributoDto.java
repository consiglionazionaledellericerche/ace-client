package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.MutableDto;
import it.cnr.si.service.dto.anagrafica.enums.TipoAttributo;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TipoEntitaOrganizzativaAttributoDto extends MutableDto {

  private String nome;
  private TipoAttributo tipo;

}
