package it.cnr.si.service.dto.anagrafica.scritture;

public class UtenteDto  {

    private Integer id;
    private String username;
    private String email;
    private Integer persona;
    private boolean inattivo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getPersona() {
        return persona;
    }

    public void setPersona(Integer persona) {
        this.persona = persona;
    }

    public boolean isInattivo() {
        return inattivo;
    }

    public void setInattivo(boolean inattivo) {
        this.inattivo = inattivo;
    }
}
