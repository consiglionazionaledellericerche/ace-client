package it.cnr.si.service.dto.anagrafica.scritture;

import java.time.LocalDate;

public class RuoloPersonaDto {

    private Integer id;
    private String note;
    private String provvedimento;
    private Boolean admin;
    private Integer persona;
    private Integer entitaOrganizzativa;
    private Integer ruolo;
    private Boolean delega;
    private Integer delegante;
    private LocalDate inizioValidita;
    private LocalDate fineValidita;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Boolean getAdmin() {
        return admin;
    }

    public void setAdmin(Boolean admin) {
        this.admin = admin;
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

    public Integer getRuolo() {
        return ruolo;
    }

    public void setRuolo(Integer ruolo) {
        this.ruolo = ruolo;
    }

    public Boolean getDelega() {
        return delega;
    }

    public void setDelega(Boolean delega) {
        this.delega = delega;
    }

    public Integer getDelegante() {
        return delegante;
    }

    public void setDelegante(Integer delegante) {
        this.delegante = delegante;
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
