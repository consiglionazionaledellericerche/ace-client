package it.cnr.si.service.dto.anagrafica.common;

import it.cnr.si.service.dto.anagrafica.base.PeriodDto;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * GerarchiaCommonDto.
 *
 * @author daniele
 * @since 06/02/19
 */
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class GerarchiaCommonDto extends PeriodDto {

  private Boolean figlioGuida;
}
