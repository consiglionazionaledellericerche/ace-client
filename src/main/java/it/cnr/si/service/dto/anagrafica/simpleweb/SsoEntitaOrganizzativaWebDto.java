package it.cnr.si.service.dto.anagrafica.simpleweb;

import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SsoEntitaOrganizzativaWebDto extends EntitaOrganizzativaWebDto {
    private String comune;
    private String indirizzo;
    private String cap;
    private String provincia;
    private String regione;
    private String nazione;
    private String codIstat;
    private String presso;
}
