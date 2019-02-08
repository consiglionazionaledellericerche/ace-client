package it.cnr.si.service.dto.anagrafica.scritture;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class SpostaGerarchiaDto {

  private Integer gerarchiaId;
  private Integer padreId;
  private LocalDate data;

}
