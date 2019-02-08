package it.cnr.si.service.dto.anagrafica.common;

import it.cnr.si.service.dto.anagrafica.base.PeriodDto;
import it.cnr.si.service.dto.anagrafica.enums.TipoAppartenenza;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * PersonaEoCommonDto.
 *
 * @author daniele
 * @since 06/02/19
 */
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PersonaEoCommonDto extends PeriodDto {

  private TipoAppartenenza tipoAppartenenza;
  private String note;
  private String provvedimento;
}
