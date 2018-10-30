package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class EntitaLocaleWebDto {

    private Integer id;
    private String descr;
    private TipoEntitaLocaleWebDto tipo;
    private String codiceIstat;
    private Set<IndirizzoEntitaLocaleWebDto> indirizziEntitaLocale;
    private Set<EntitaOrganizzativaWebDto> entitaOrganizzative;
    public IndirizzoWebDto indirizzoPrincipale;
    public Set<IndirizzoWebDto> indirizzi;

    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();

    private LocalDate inizioValidita;
    private LocalDate fineValidita;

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

    public TipoEntitaLocaleWebDto getTipo() {
        return tipo;
    }

    public void setTipo(TipoEntitaLocaleWebDto tipo) {
        this.tipo = tipo;
    }

    public String getCodiceIstat() {
        return codiceIstat;
    }

    public void setCodiceIstat(String codiceIstat) {
        this.codiceIstat = codiceIstat;
    }

    public Set<IndirizzoEntitaLocaleWebDto> getIndirizziEntitaLocale() {
        return indirizziEntitaLocale;
    }

    public void setIndirizziEntitaLocale(Set<IndirizzoEntitaLocaleWebDto> indirizziEntitaLocale) {
        this.indirizziEntitaLocale = indirizziEntitaLocale;
    }

    public Set<EntitaOrganizzativaWebDto> getEntitaOrganizzative() {
        return entitaOrganizzative;
    }

    public void setEntitaOrganizzative(Set<EntitaOrganizzativaWebDto> entitaOrganizzative) {
        this.entitaOrganizzative = entitaOrganizzative;
    }

    public IndirizzoWebDto getIndirizzoPrincipale() {
        return indirizzoPrincipale;
    }

    public void setIndirizzoPrincipale(IndirizzoWebDto indirizzoPrincipale) {
        this.indirizzoPrincipale = indirizzoPrincipale;
    }

    public Set<IndirizzoWebDto> getIndirizzi() {
        return indirizzi;
    }

    public void setIndirizzi(Set<IndirizzoWebDto> indirizzi) {
        this.indirizzi = indirizzi;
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
}
