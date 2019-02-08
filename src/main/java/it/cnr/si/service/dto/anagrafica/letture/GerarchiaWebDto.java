package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.common.GerarchiaCommonDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoGerarchiaDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GerarchiaWebDto extends GerarchiaCommonDto {

  private EntitaOrganizzativaWebDto padre;
  private EntitaOrganizzativaWebDto figlio;
  private TipoGerarchiaDto tipo;
}
