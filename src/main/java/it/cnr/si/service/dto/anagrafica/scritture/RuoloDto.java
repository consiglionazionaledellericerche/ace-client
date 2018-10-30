package it.cnr.si.service.dto.anagrafica.scritture;

public class RuoloDto {

    private Integer id;
    public String descr;
    public String sigla;
    public Integer[] contesti;
    public Integer[] tipiEntitaOrganizzativa;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public Integer[] getContesti() {
        return contesti;
    }

    public void setContesti(Integer[] contesti) {
        this.contesti = contesti;
    }

    public Integer[] getTipiEntitaOrganizzativa() {
        return tipiEntitaOrganizzativa;
    }

    public void setTipiEntitaOrganizzativa(Integer[] tipiEntitaOrganizzativa) {
        this.tipiEntitaOrganizzativa = tipiEntitaOrganizzativa;
    }
}
