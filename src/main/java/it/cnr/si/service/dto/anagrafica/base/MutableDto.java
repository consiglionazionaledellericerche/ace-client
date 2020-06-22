package it.cnr.si.service.dto.anagrafica.base;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;

/**
 * MutableDto.
 *
 * @author daniele
 * @since 05/02/19
 */
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MutableDto extends BaseDto {

  private String utenteUva;
  private LocalDateTime dataUva;

}
