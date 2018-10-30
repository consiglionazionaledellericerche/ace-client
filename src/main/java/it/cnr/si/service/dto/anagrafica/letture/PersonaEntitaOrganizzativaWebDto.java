package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.scritture.PersonaEntitaOrganizzativaDto;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;
import it.cnr.si.service.dto.anagrafica.enums.TipoAppartenenza;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class PersonaEntitaOrganizzativaWebDto {

    private Integer id;

    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();
    private LocalDate inizioValidita;
    private LocalDate fineValidita;
    private PersonaWebDto persona;
    private EntitaOrganizzativaWebDto entitaOrganizzativa;
    private TipoAppartenenza tipoAppartenenza;
    private String note;
    private String provvedimento;

    public PersonaEntitaOrganizzativaDto toInputDto() {
        PersonaEntitaOrganizzativaDto nuova = new PersonaEntitaOrganizzativaDto();
        nuova.setPersona(persona.getId());
        nuova.setEntitaOrganizzativa(entitaOrganizzativa.getId());
        nuova.setTipoAppartenenza(tipoAppartenenza);
        nuova.setNote(note);
        nuova.setProvvedimento(provvedimento);
        nuova.setInizioValidita(getInizioValidita());
        nuova.setFineValidita(getFineValidita());
        nuova.setId(getId());
        return nuova;
    }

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

    public PersonaWebDto getPersona() {
        return persona;
    }

    public void setPersona(PersonaWebDto persona) {
        this.persona = persona;
    }

    public EntitaOrganizzativaWebDto getEntitaOrganizzativa() {
        return entitaOrganizzativa;
    }

    public void setEntitaOrganizzativa(EntitaOrganizzativaWebDto entitaOrganizzativa) {
        this.entitaOrganizzativa = entitaOrganizzativa;
    }

    public TipoAppartenenza getTipoAppartenenza() {
        return tipoAppartenenza;
    }

    public void setTipoAppartenenza(TipoAppartenenza tipoAppartenenza) {
        this.tipoAppartenenza = tipoAppartenenza;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getProvvedimento() {
        return provvedimento;
    }

    public void setProvvedimento(String provvedimento) {
        this.provvedimento = provvedimento;
    }
}
