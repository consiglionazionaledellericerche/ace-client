package it.cnr.si.service.dto.anagrafica.simpleweb;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class SimpleRuoloUtenteMigraWebDto extends SimpleWebPeriodDto {

  private Integer id;

  private SimpleUtenteWebDto utente;

  private SimpleRuoloWebDto ruolo;

  private SimpleEntitaOrganizzativaWebDto entitaOrganizzativa;

  private String utenteUva;

  private LocalDateTime dataUva;
}
