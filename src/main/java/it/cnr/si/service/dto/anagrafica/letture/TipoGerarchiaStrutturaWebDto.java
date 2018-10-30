package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;

import java.util.HashSet;
import java.util.Set;

public class TipoGerarchiaStrutturaWebDto {

    private Integer id;

    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();
    private Boolean modifica;
    private Integer ordine;
    private TipoGerarchiaWebDto tipoGerarchia;
    private TipoEntitaOrganizzativaWebDto padre;
    private TipoEntitaOrganizzativaWebDto figlio;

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

    public TipoGerarchiaWebDto getTipoGerarchia() {
        return tipoGerarchia;
    }

    public void setTipoGerarchia(TipoGerarchiaWebDto tipoGerarchia) {
        this.tipoGerarchia = tipoGerarchia;
    }

    public TipoEntitaOrganizzativaWebDto getPadre() {
        return padre;
    }

    public void setPadre(TipoEntitaOrganizzativaWebDto padre) {
        this.padre = padre;
    }

    public TipoEntitaOrganizzativaWebDto getFiglio() {
        return figlio;
    }

    public void setFiglio(TipoEntitaOrganizzativaWebDto figlio) {
        this.figlio = figlio;
    }
}
