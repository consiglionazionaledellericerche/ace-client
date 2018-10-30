package it.cnr.si.service.dto.anagrafica.scritture;


import it.cnr.si.service.dto.anagrafica.enums.TipoContratto;

import java.time.LocalDate;

public class PersonaDto  {

    private Integer id;
    private String nome;
    private String cognome;
    private Integer matricola;
    private String sesso;
    private LocalDate dataNascita;
    private LocalDate dataCessazione;
    private LocalDate dataPrevistaCessazione;
    private String codiceFiscale;
    private String username;
    private TipoContratto tipoContratto;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public TipoContratto getTipoContratto() {
        return tipoContratto;
    }

    public void setTipoContratto(TipoContratto tipoContratto) {
        this.tipoContratto = tipoContratto;
    }
}
