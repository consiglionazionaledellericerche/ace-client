package it.cnr.si.service.dto.anagrafica.simpleweb;

import it.cnr.si.service.dto.anagrafica.base.SimpleDto;
import it.cnr.si.service.dto.anagrafica.enums.TipoRuolo;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class SimpleRuoloWebDto implements SimpleDto {

  private String sigla;

  private String descr;

  private TipoRuolo tipoRuolo;

  private SimpleContestoWebDto contesto;

  private Set<SimpleRuoloWebDto> ruoliGruppoAssociati;
}