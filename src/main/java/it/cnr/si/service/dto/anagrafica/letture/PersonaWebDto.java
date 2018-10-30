package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;
import it.cnr.si.service.dto.anagrafica.enums.TipoContratto;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class PersonaWebDto  {

    private Integer id;

    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();
    private String nome;
    private String cognome;
    private Integer matricola;
    private String sesso;
    private LocalDate dataNascita;
    private String codiceFiscale;
    private String username;
    private LocalDate dataCessazione;
    private LocalDate dataPrevistaCessazione;
    private TipoContratto tipoContratto;
    private EntitaOrganizzativaWebDto sede;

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

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public Integer getMatricola() {
        return matricola;
    }

    public void setMatricola(Integer matricola) {
        this.matricola = matricola;
    }

    public String getSesso() {
        return sesso;
    }

    public void setSesso(String sesso) {
        this.sesso = sesso;
    }

    public LocalDate getDataNascita() {
        return dataNascita;
    }

    public void setDataNascita(LocalDate dataNascita) {
        this.dataNascita = dataNascita;
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDate getDataCessazione() {
        return dataCessazione;
    }

    public void setDataCessazione(LocalDate dataCessazione) {
        this.dataCessazione = dataCessazione;
    }

    public LocalDate getDataPrevistaCessazione() {
        return dataPrevistaCessazione;
    }

    public void setDataPrevistaCessazione(LocalDate dataPrevistaCessazione) {
        this.dataPrevistaCessazione = dataPrevistaCessazione;
    }

    public TipoContratto getTipoContratto() {
        return tipoContratto;
    }

    public void setTipoContratto(TipoContratto tipoContratto) {
        this.tipoContratto = tipoContratto;
    }

    public EntitaOrganizzativaWebDto getSede() {
        return sede;
    }

    public void setSede(EntitaOrganizzativaWebDto sede) {
        this.sede = sede;
    }
}
