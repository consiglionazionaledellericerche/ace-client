package it.cnr.si.service.dto.anagrafica.common;

import it.cnr.si.service.dto.anagrafica.base.PeriodDto;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * EntitaLocaleCommonDto.
 *
 * @author daniele
 * @since 05/02/19
 */
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EntitaLocaleCommonDto extends PeriodDto {

  private String descr;
  private String codiceIstat;
}
