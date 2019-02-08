package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.scritture.EntitaOrganizzativaDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoEntitaOrganizzativaDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntitaOrganizzativaWebDto extends EntitaOrganizzativaDto {

  private TipoEntitaOrganizzativaDto tipo;
  private IndirizzoWebDto indirizzoPrincipale;

}
