package it.cnr.si.service.dto.anagrafica.common;

import it.cnr.si.service.dto.anagrafica.base.PeriodDto;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * RuoloBaseCommonDto.
 *
 * @author daniele
 * @since 06/02/19
 */
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RuoloBaseCommonDto extends PeriodDto {

  private String note;
  private String provvedimento;
  private Boolean admin;
  private Boolean attivo;
  private Boolean delega;

}
