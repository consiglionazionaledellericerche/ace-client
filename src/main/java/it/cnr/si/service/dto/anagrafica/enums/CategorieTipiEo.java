package it.cnr.si.service.dto.anagrafica.enums;

import lombok.Getter;

/**
 * CategorieTipiEo.
 *
 * @author daniele
 * @since 16/11/18
 */
@Getter
public enum CategorieTipiEo {
  SEDI("Sedi", "sedi"),
  PROGETTI("Progetti", "progetti");

  private final String descr;
  private final String sigla;

  CategorieTipiEo(String descr, String sigla) {
    this.descr = descr;
    this.sigla = sigla;
  }

}
