package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.BaseDto;
import it.cnr.si.service.dto.anagrafica.enums.Carattere;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ModificaEntitaOrganizzativaDto extends BaseDto {

  private String denominazione;
  private String denominazioneBreve;
  private String sigla;
  private String idnsip;
  private String cdsuo;
  private Carattere carattere;
  private Integer tipo;
  private Integer entitaLocale;
  private String email;
  private String pec;
  private String sitoweb;
  private String telefono;
  private String fax;

}
