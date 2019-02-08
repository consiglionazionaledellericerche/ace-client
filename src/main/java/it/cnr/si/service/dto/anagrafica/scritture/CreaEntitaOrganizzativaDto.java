package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreaEntitaOrganizzativaDto extends EntitaOrganizzativaDto {

  private Integer tipo;

}
