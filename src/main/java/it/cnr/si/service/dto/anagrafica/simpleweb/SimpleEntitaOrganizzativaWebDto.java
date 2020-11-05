package it.cnr.si.service.dto.anagrafica.simpleweb;

import it.cnr.si.service.dto.anagrafica.base.SimpleDto;
import it.cnr.si.service.dto.anagrafica.letture.IndirizzoWebDto;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter(AccessLevel.PUBLIC)
public class SimpleEntitaOrganizzativaWebDto implements SimpleDto {

    private Integer id;

    private String sigla;

    private String idnsip;

    private String cdsuo;

    private String denominazione;

    private SimpleTipoEntitaOrganizzativaWebDto tipo;

    private IndirizzoWebDto indirizzoPrincipale;
}
