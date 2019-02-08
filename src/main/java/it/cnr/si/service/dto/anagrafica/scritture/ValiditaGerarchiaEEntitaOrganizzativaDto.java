package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.PeriodDto;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ValiditaGerarchiaEEntitaOrganizzativaDto extends PeriodDto {

  private LocalDate dataRif;
}
