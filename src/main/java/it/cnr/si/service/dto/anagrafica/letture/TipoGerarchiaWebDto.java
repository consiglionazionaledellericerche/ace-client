package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.enums.CategoriaGerarchia;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;

import java.util.HashSet;
import java.util.Set;

public class TipoGerarchiaWebDto {

    private Integer id;

    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();
    private String descr;
    private String sigla;
    private CategoriaGerarchia categoria;
    private Integer utilizzo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Set<GrantPermission> getPermissions() {
        return permissions;
    }

    public void setPermissions(Set<GrantPermission> permissions) {
        this.permissions = permissions;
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

    public Integer getUtilizzo() {
        return utilizzo;
    }

    public void setUtilizzo(Integer utilizzo) {
        this.utilizzo = utilizzo;
    }
}
