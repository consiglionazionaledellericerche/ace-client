package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.common.RuoloBaseCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RuoloUtenteWebDto extends RuoloBaseCommonDto {

  private UtenteWebDto utente;
  private EntitaOrganizzativaWebDto entitaOrganizzativa;
  private RuoloWebDto ruolo;
  private UtenteWebDto delegante;

}
