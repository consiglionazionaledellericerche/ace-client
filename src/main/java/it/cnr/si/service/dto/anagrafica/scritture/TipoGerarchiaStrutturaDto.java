package it.cnr.si.service.dto.anagrafica.scritture;

public class TipoGerarchiaStrutturaDto {

    private Integer id;
    public Integer tipoGerarchia;
    public Integer padre;
    public Integer figlio;
    public Boolean modifica;
    public Integer ordine;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getTipoGerarchia() {
        return tipoGerarchia;
    }

    public void setTipoGerarchia(Integer tipoGerarchia) {
        this.tipoGerarchia = tipoGerarchia;
    }

    public Integer getPadre() {
        return padre;
    }

    public void setPadre(Integer padre) {
        this.padre = padre;
    }

    public Integer getFiglio() {
        return figlio;
    }

    public void setFiglio(Integer figlio) {
        this.figlio = figlio;
    }

    public Boolean getModifica() {
        return modifica;
    }

    public void setModifica(Boolean modifica) {
        this.modifica = modifica;
    }

    public Integer getOrdine() {
        return ordine;
    }

    public void setOrdine(Integer ordine) {
        this.ordine = ordine;
    }
}
