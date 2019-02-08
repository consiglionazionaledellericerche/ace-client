package it.cnr.si.service.dto.anagrafica.letture;

import it.cnr.si.service.dto.anagrafica.base.MutableDto;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(of = {"comune", "via", "civico"})
public class IndirizzoWebDto extends MutableDto {

  private String via;
  private String civico;
  private String localita;
  private String comune;
  private String provincia;
  private String siglaProvincia;
  private String nazione;
  private String cap;
  private Integer geoId;
  private String comuneCodiceCnr;
  private Integer geoCapId;
  private Integer geoComuneId;

}
