package it.cnr.si.service.dto.anagrafica.simpleweb;

import it.cnr.si.service.dto.anagrafica.base.SimpleDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SimpleTipoEntitaOrganizzativaWebDto implements SimpleDto {

    private String descr;

    private String sigla;
}
