package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.scritture.EntitaOrganizzativaDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoEntitaOrganizzativaDto;
import it.cnr.si.service.dto.anagrafica.scritture.TipoEntitaOrganizzativaWebDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntitaOrganizzativaWebDtoForGerarchia extends EntitaOrganizzativaDto {

  private TipoEntitaOrganizzativaWebDto tipo;
  private IndirizzoWebDto indirizzoPrincipale;

}
