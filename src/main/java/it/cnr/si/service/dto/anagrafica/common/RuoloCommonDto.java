package it.cnr.si.service.dto.anagrafica.common;

import it.cnr.si.service.dto.anagrafica.base.MutableDto;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * RuoloCommonDto.
 *
 * @author daniele
 * @since 06/02/19
 */
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RuoloCommonDto extends MutableDto {

  private String descr;
  private String sigla;
  private Integer padre;
  private boolean assegnabileGlobalmente;
}
