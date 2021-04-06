package it.cnr.si.service.dto.anagrafica.simpleweb;

import it.cnr.si.service.dto.anagrafica.base.SimpleDto;
import it.cnr.si.service.dto.anagrafica.enums.TipoContratto;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class SimplePersonaWebDto implements SimpleDto {

  private Integer id;

  private String nome;

  private String cognome;

  private String codiceFiscale;

  private Integer matricola;

  private LocalDate dataCessazione;

  private LocalDate dataPrevistaCessazione;

  private TipoContratto tipoContratto;

  private SimpleEntitaOrganizzativaWebDto sede;

  private SimpleEntitaOrganizzativaWebDto lastSede;

  private String livello;

  private String profilo;
}
