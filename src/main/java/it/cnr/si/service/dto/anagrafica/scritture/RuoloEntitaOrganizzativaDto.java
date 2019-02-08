package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.RuoloBaseCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RuoloEntitaOrganizzativaDto extends RuoloBaseCommonDto {

  private Integer entitaOrganizzativaSorgente;
  private Integer entitaOrganizzativaDestinazione;
  private Integer ruolo;
  private Integer delegante;

}
