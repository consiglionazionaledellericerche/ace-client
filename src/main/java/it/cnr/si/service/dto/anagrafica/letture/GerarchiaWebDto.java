package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class GerarchiaWebDto {

    private Integer id;

    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();
    private LocalDate inizioValidita;
    private LocalDate fineValidita;
    private Boolean figlioGuida;
    private EntitaOrganizzativaWebDto padre;
    private EntitaOrganizzativaWebDto figlio;
    private TipoGerarchiaWebDto tipo;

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

    public LocalDate getInizioValidita() {
        return inizioValidita;
    }

    public void setInizioValidita(LocalDate inizioValidita) {
        this.inizioValidita = inizioValidita;
    }

    public LocalDate getFineValidita() {
        return fineValidita;
    }

    public void setFineValidita(LocalDate fineValidita) {
        this.fineValidita = fineValidita;
    }

    public Boolean getFiglioGuida() {
        return figlioGuida;
    }

    public void setFiglioGuida(Boolean figlioGuida) {
        this.figlioGuida = figlioGuida;
    }

    public EntitaOrganizzativaWebDto getPadre() {
        return padre;
    }

    public void setPadre(EntitaOrganizzativaWebDto padre) {
        this.padre = padre;
    }

    public EntitaOrganizzativaWebDto getFiglio() {
        return figlio;
    }

    public void setFiglio(EntitaOrganizzativaWebDto figlio) {
        this.figlio = figlio;
    }

    public TipoGerarchiaWebDto getTipo() {
        return tipo;
    }

    public void setTipo(TipoGerarchiaWebDto tipo) {
        this.tipo = tipo;
    }
}
