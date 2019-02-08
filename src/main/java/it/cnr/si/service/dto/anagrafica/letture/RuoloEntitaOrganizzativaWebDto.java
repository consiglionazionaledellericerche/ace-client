package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.common.RuoloBaseCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RuoloEntitaOrganizzativaWebDto extends RuoloBaseCommonDto {

  private EntitaOrganizzativaWebDto entitaOrganizzativaSorgente;
  private EntitaOrganizzativaWebDto entitaOrganizzativaDestinazione;
  private RuoloWebDto ruolo;
  private UtenteWebDto delegante;
}
