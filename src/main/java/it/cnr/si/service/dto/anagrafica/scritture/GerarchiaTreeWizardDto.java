package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.enums.Carattere;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class GerarchiaTreeWizardDto {

  public static final Integer GENERALE = 1;
  public static final Integer ISTITUTO = 2;
  public static final Integer ISTITUTO_SEDE_PRINCIPALE = 3;
  public static final Integer SEDE_PRINCIPALE = 4;
  public static final Integer SEDE_SECONDARIA = 5;
  public static final Integer ENTITA_ESISTENTE_IN_GERARCHIA = 6;

  // Mode
  private Integer mode;

  // Gerarchia
  private Integer tipoGerarchia;
  private Integer padre;
  private boolean figlioguida;

  // Validita
  private LocalDate inizioValidita;
  private LocalDate fineValidita;

  // Entita organizzativa
  private String denominazione;
  private String denominazioneBreve;
  private String sigla;
  private String idnsip;
  private String cdsuo;
  private Carattere carattere;
  private Integer tipo;
  private Integer entitaOrganizzativa;
  private String email;
  private String pec;
  private String telefono;
  private String sitoweb;
  private String fax;
  // Sub entita organizzativa
  private String subCdsuo;
  private String subIdnsip;
  // Entita locale
  private Integer entitaLocale;

}
