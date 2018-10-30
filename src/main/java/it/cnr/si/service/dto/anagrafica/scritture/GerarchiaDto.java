package it.cnr.si.service.dto.anagrafica.scritture;

import java.time.LocalDate;

public class GerarchiaDto {

    private Integer id;
    private Boolean figlioGuida;
    private Integer padre;
    private Integer figlio;
    private Integer tipo;
    private LocalDate inizioValidita;
    private LocalDate fineValidita;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Boolean getFiglioGuida() {
        return figlioGuida;
    }

    public void setFiglioGuida(Boolean figlioGuida) {
        this.figlioGuida = figlioGuida;
    }

    public Integer getPadre() {
        return padre;
    }

    public void setPadre(Integer padre) {
        this.padre = padre;
    }

    public Integer getFiglio() {
        return figlio;
    }

    public void setFiglio(Integer figlio) {
        this.figlio = figlio;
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
