package it.cnr.si.service.dto.anagrafica.common;

import it.cnr.si.service.dto.anagrafica.base.MutableDto;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * TipoEoAttributoValoreCommonDto.
 *
 * @author daniele
 * @since 06/02/19
 */
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TipoEoAttributoValoreCommonDto extends MutableDto {

  private Integer target;
  private String valore;

}
