package it.cnr.si.service.dto.anagrafica.scritture;

import java.time.LocalDate;

public class CreaEntitaOrganizzativaDto {

    private Integer id;
    private String denominazione;
    private String denominazioneBreve;
    private String sigla;
    private String idnsip;
    private String cdsuo;
    private String carattere;
    private Integer tipo;
    private LocalDate inizioValidita;
    private LocalDate fineValidita;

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

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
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
