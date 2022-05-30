package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.base.MutableDto;
import it.cnr.si.service.dto.anagrafica.enums.TipoContratto;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Setter
@ToString
public class PersonaDto extends MutableDto {

  private String nome;
  private String cognome;
  private Integer matricola;
  private String sesso;
  private LocalDate dataNascita;
  private String codiceFiscale;
  @Deprecated
  private String username;
  private Integer utente;
  private TipoContratto tipoContratto;
  private LocalDate dataCessazione;
  private LocalDate dataPrevistaCessazione;
  private String livello;
  private String profilo;
  private Boolean dipendente;
  private String livelloProfilo;

}
