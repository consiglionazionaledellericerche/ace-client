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

  AREA("Area", "AREA"),
  DIPARTIMENTO("Dipartimento", "DIP"),
  SEDE_PRINCIPALE_ISTITUTO("Sede principale istituto", "SPRINC"),
  SEDE_SECONDARIA_ISTITUTO("Sede secondaria istituto", "SSEC"),
  ISTITUTO("Istituto", "IST"),
  UNITA_RICERCA_PRESSO_TERZI("Unità di ricerca presso terzi", "URICTER"),
  RSU("Rappresentanza Sindacale Unitaria", "RSU"),
  SEDE_ESTERNA("Sede esterna", "SEDEXT"),
  UFFICIO("Ufficio", "UFF"),
  UFFICIO_NON_DIRIGENZIALE("Ufficio non dirigenziale", "UFFNODIR"),
  STRUTTURA_DI_PARTICOLARE_RILIEVO("Struttura di particolare rilievo", "STRRIL"),
  SEDE_DI_LAVORO("Sede di lavoro", "SL");

  private final String descr;
  private final String sigla;

  TipiEntitaOrganizzativa(String descr, String sigla) {
    this.descr = descr;
    this.sigla = sigla;
  }
}
