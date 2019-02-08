package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.common.EntitaLocaleCommonDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntitaLocaleDto extends EntitaLocaleCommonDto {

  private Integer tipo;
  private Integer[] entitaOrganizzative = {};
  private Integer indirizzoPrincipale;
  private Integer[] altriIndirizzi = {};

}
