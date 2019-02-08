package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.base.BaseDto;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
public class TipoEntitaLocaleWebDto extends BaseDto {

    private String descr;
    private String sigla;

}
