package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.common.TipoGerarchiaStrutturaCommonDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoEntitaOrganizzativaDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoGerarchiaDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TipoGerarchiaStrutturaWebDto extends TipoGerarchiaStrutturaCommonDto {

  private TipoGerarchiaDto tipoGerarchia;
  private TipoEntitaOrganizzativaDto padre;
  private TipoEntitaOrganizzativaDto figlio;

}
