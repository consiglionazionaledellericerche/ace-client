package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.PeriodDto;
import it.cnr.si.service.dto.anagrafica.enums.Carattere;
import lombok.Getter;
import lombok.Setter;

/**
 * EntitaOrganizzativaDto.
 *
 * @author daniele
 * @since 05/02/19
 */
@Getter
@Setter
public class EntitaOrganizzativaDto extends PeriodDto {

  private String denominazione;
  private String denominazioneBreve;
  private String sigla;
  private String idnsip;
  private String cdsuo;
  private Carattere carattere;
  // contacts
  private String email;
  private String pec;
  private String sitoweb;
  private String telefono;
  private String fax;

  private Integer entitaLocale;

}
