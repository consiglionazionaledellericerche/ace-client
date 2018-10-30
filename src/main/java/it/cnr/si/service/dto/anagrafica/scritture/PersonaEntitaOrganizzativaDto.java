package it.cnr.si.service.dto.anagrafica.scritture;

import it.cnr.si.service.dto.anagrafica.enums.TipoAppartenenza;

import java.time.LocalDate;

public class PersonaEntitaOrganizzativaDto {

    private Integer id;
    private Integer persona;
    private Integer entitaOrganizzativa;
    private TipoAppartenenza tipoAppartenenza;
    private String note;
    private String provvedimento;
    private LocalDate inizioValidita;
    private LocalDate fineValidita;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPersona() {
        return persona;
    }

    public void setPersona(Integer persona) {
        this.persona = persona;
    }

    public Integer getEntitaOrganizzativa() {
        return entitaOrganizzativa;
    }

    public void setEntitaOrganizzativa(Integer entitaOrganizzativa) {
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
}
