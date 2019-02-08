package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.base.BaseDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IndirizzoEntitaLocaleWebDto extends BaseDto {

  private IndirizzoWebDto indirizzo;
  private Boolean principale;

}
