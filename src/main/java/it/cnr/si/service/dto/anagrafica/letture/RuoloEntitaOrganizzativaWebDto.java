package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class RuoloEntitaOrganizzativaWebDto  {

    private Integer id;

    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();
    private LocalDate inizioValidita;
    private LocalDate fineValidita;
    private EntitaOrganizzativaWebDto entitaOrganizzativaSorgente;
    private EntitaOrganizzativaWebDto entitaOrganizzativaDestinazione;
    private RuoloWebDto ruolo;
    private String note;
    private String provvedimento;
    private Boolean admin;
    private boolean attivo;
    private boolean delega;
    private UtenteWebDto delegante;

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

    public EntitaOrganizzativaWebDto getEntitaOrganizzativaSorgente() {
        return entitaOrganizzativaSorgente;
    }

    public void setEntitaOrganizzativaSorgente(EntitaOrganizzativaWebDto entitaOrganizzativaSorgente) {
        this.entitaOrganizzativaSorgente = entitaOrganizzativaSorgente;
    }

    public EntitaOrganizzativaWebDto getEntitaOrganizzativaDestinazione() {
        return entitaOrganizzativaDestinazione;
    }

    public void setEntitaOrganizzativaDestinazione(EntitaOrganizzativaWebDto entitaOrganizzativaDestinazione) {
        this.entitaOrganizzativaDestinazione = entitaOrganizzativaDestinazione;
    }

    public RuoloWebDto getRuolo() {
        return ruolo;
    }

    public void setRuolo(RuoloWebDto ruolo) {
        this.ruolo = ruolo;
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

    public boolean isAttivo() {
        return attivo;
    }

    public void setAttivo(boolean attivo) {
        this.attivo = attivo;
    }

    public boolean isDelega() {
        return delega;
    }

    public void setDelega(boolean delega) {
        this.delega = delega;
    }

    public UtenteWebDto getDelegante() {
        return delegante;
    }

    public void setDelegante(UtenteWebDto delegante) {
        this.delegante = delegante;
    }
}
