package it.cnr.si.service.dto.anagrafica.enums;

import lombok.Getter;

/**
 * Contesti.
 *
 * @author daniele
 * @since 15/06/18
 */
@Getter
public enum Contesti {

  SISTEMA("Ruoli di Sistema", "sistema"),
  SCRIVANIA_DIGITALE("Scrivania Digitale", "scrivania-digitale");

  private final String descr;
  private final String sigla;

  Contesti(String descr, String sigla) {
    this.descr = descr;
    this.sigla = sigla;
  }
}
