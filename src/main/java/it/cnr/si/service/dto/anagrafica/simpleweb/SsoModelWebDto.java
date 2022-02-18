package it.cnr.si.service.dto.anagrafica.simpleweb;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class SsoModelWebDto {

  private String siglaRuolo;

  private Set<SsoEntitaOrganizzativaWebDto> entitaOrganizzative;
}
