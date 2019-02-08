package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.scritture.ContestoDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContestoWebDto extends ContestoDto {

  private Integer[] ruoli = {};
}
