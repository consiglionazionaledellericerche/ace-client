package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;

import java.util.HashSet;
import java.util.Set;

public class EntitaOrganizzativaWebDto {

    private Integer id;
    private String denominazione;
    private String denominazioneBreve;
    private String sigla;
    private String idnsip;
    private String cdsuo;
    private String carattere;
    private TipoEntitaOrganizzativaWebDto tipo;
    private Integer entitaLocale;
    private IndirizzoWebDto indirizzoPrincipale;

    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDenominazione() {
        return denominazione;
    }

    public void setDenominazione(String denominazione) {
        this.denominazione = denominazione;
    }

    public String getDenominazioneBreve() {
        return denominazioneBreve;
    }

    public void setDenominazioneBreve(String denominazioneBreve) {
        this.denominazioneBreve = denominazioneBreve;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getIdnsip() {
        return idnsip;
    }

    public void setIdnsip(String idnsip) {
        this.idnsip = idnsip;
    }

    public String getCdsuo() {
        return cdsuo;
    }

    public void setCdsuo(String cdsuo) {
        this.cdsuo = cdsuo;
    }

    public String getCarattere() {
        return carattere;
    }

    public void setCarattere(String carattere) {
        this.carattere = carattere;
    }

    public TipoEntitaOrganizzativaWebDto getTipo() {
        return tipo;
    }

    public void setTipo(TipoEntitaOrganizzativaWebDto tipo) {
        this.tipo = tipo;
    }

    public Integer getEntitaLocale() {
        return entitaLocale;
    }

    public void setEntitaLocale(Integer entitaLocale) {
        this.entitaLocale = entitaLocale;
    }

    public IndirizzoWebDto getIndirizzoPrincipale() {
        return indirizzoPrincipale;
    }

    public void setIndirizzoPrincipale(IndirizzoWebDto indirizzoPrincipale) {
        this.indirizzoPrincipale = indirizzoPrincipale;
    }

    public Set<GrantPermission> getPermissions() {
        return permissions;
    }

    public void setPermissions(Set<GrantPermission> permissions) {
        this.permissions = permissions;
    }
}
