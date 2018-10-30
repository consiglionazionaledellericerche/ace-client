package it.cnr.si.service.dto.anagrafica.scritture;

import java.time.LocalDate;

public class EntitaLocaleDto {

    private Integer id;
    private String descr;
    private Integer tipo;
    private String codiceIstat;
    private Integer[] entitaOrganizzative;
    private Integer indirizzoPrincipale;
    private Integer[] altriIndirizzi;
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

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    public String getCodiceIstat() {
        return codiceIstat;
    }

    public void setCodiceIstat(String codiceIstat) {
        this.codiceIstat = codiceIstat;
    }

    public Integer[] getEntitaOrganizzative() {
        return entitaOrganizzative;
    }

    public void setEntitaOrganizzative(Integer[] entitaOrganizzative) {
        this.entitaOrganizzative = entitaOrganizzative;
    }

    public Integer getIndirizzoPrincipale() {
        return indirizzoPrincipale;
    }

    public void setIndirizzoPrincipale(Integer indirizzoPrincipale) {
        this.indirizzoPrincipale = indirizzoPrincipale;
    }

    public Integer[] getAltriIndirizzi() {
        return altriIndirizzi;
    }

    public void setAltriIndirizzi(Integer[] altriIndirizzi) {
        this.altriIndirizzi = altriIndirizzi;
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
