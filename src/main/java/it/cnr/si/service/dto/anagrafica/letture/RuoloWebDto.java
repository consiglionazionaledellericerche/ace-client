package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;

import java.util.HashSet;
import java.util.Set;

public class RuoloWebDto  {

    private Integer id;
    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();
    private String descr;
    private String sigla;
    private Integer padre;
    private boolean assegnabileGlobalmente;
    private Set<RuoloWebDto> figli;
    private Set<ContestoWebDto> contesti;
    private Set<TipoEntitaOrganizzativaWebDto> tipiEntitaOrganizzativa;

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

    public Integer getPadre() {
        return padre;
    }

    public void setPadre(Integer padre) {
        this.padre = padre;
    }

    public boolean isAssegnabileGlobalmente() {
        return assegnabileGlobalmente;
    }

    public void setAssegnabileGlobalmente(boolean assegnabileGlobalmente) {
        this.assegnabileGlobalmente = assegnabileGlobalmente;
    }

    public Set<RuoloWebDto> getFigli() {
        return figli;
    }

    public void setFigli(Set<RuoloWebDto> figli) {
        this.figli = figli;
    }

    public Set<ContestoWebDto> getContesti() {
        return contesti;
    }

    public void setContesti(Set<ContestoWebDto> contesti) {
        this.contesti = contesti;
    }

    public Set<TipoEntitaOrganizzativaWebDto> getTipiEntitaOrganizzativa() {
        return tipiEntitaOrganizzativa;
    }

    public void setTipiEntitaOrganizzativa(Set<TipoEntitaOrganizzativaWebDto> tipiEntitaOrganizzativa) {
        this.tipiEntitaOrganizzativa = tipiEntitaOrganizzativa;
    }
}
