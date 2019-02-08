package it.cnr.si.service.dto.anagrafica.base;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * PeriodDto.
 *
 * @author daniele
 * @since 08/06/18
 */
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PeriodDto extends MutableDto {

  private LocalDate inizioValidita;
  private LocalDate fineValidita;

}
