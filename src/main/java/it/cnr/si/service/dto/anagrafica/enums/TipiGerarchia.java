package it.cnr.si.service.dto.anagrafica.enums;

import lombok.Getter;

/**
 * TipiGerarchia.
 *
 * @author daniele
 * @since 07/05/18
 */
@Getter
public enum TipiGerarchia {
  STRUTTURA_SCIENTIFICA("Struttura Scientifica", "SCIENTIF"),
  AMMINISTRAZIONE_CENTRALE("Amministrazione Centrale", "AMMCEN"),
  RSU("Rappresentanza Sindacale Unitaria", "RSU");

  private final String descr;
  private final String sigla;

  TipiGerarchia(String descr, String sigla) {
    this.descr = descr;
    this.sigla = sigla;
  }
}
