package it.cnr.si.service.dto.anagrafica.enums;

import lombok.Getter;

/**
 * TipiEntitaOrganizzativa.
 *
 * @author daniele
 * @since 28/05/18
 */
@Getter
public enum TipiEntitaOrganizzativa {

  AREA("Area", ""),
  DIPARTIMENTO("Dipartimento", ""),
  SEDE_PRINCIPALE_ISTITUTO("Sede principale istituto", ""),
  SEDE_SECONDARIA_ISTITUTO("Sede secondaria istituto", ""),
  ISTITUTO("Istituto", ""),
  UNITA_RICERCA_PRESSO_TERZI("Unità di ricerca presso terzi", ""),
  RSU("Rappresentanza Sindacale Unitaria", ""),
  SEDE_ESTERNA("Sede esterna", ""),
  UFFICIO("Ufficio", ""),
  UFFICIO_NON_DIRIGENZIALE("Ufficio non dirigenziale", ""),
  STRUTTURA_DI_PARTICOLARE_RILIEVO("Struttura di particolare rilievo", ""),
  SEDE_DI_LAVORO("Sede di lavoro", "");

  private final String descr;
  private final String sigla;

  TipiEntitaOrganizzativa(String descr, String sigla) {
    this.descr = descr;
    this.sigla = sigla;
  }
}
