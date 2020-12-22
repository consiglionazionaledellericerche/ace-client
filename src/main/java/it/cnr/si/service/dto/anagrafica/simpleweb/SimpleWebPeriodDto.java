package it.cnr.si.service.dto.anagrafica.simpleweb;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class SimpleWebPeriodDto {
  private LocalDate inizioValidita;

  private LocalDate fineValidita;
}
