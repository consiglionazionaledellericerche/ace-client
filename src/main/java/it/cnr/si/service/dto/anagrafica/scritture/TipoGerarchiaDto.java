package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.enums.CategoriaGerarchia;

public class TipoGerarchiaDto {

    private Integer id;
    public String descr;
    public String sigla;
    private CategoriaGerarchia categoria;
    private Integer[] tipiEntitaOrganizzativa;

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

    public CategoriaGerarchia getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaGerarchia categoria) {
        this.categoria = categoria;
    }

    public Integer[] getTipiEntitaOrganizzativa() {
        return tipiEntitaOrganizzativa;
    }

    public void setTipiEntitaOrganizzativa(Integer[] tipiEntitaOrganizzativa) {
        this.tipiEntitaOrganizzativa = tipiEntitaOrganizzativa;
    }
}
