package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;

import java.util.HashSet;
import java.util.Set;

public class UtenteWebDto {

    private Integer id;

    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();
    private String username;
    private String email;
    private PersonaWebDto persona;
    private boolean inattivo;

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

    public PersonaWebDto getPersona() {
        return persona;
    }

    public void setPersona(PersonaWebDto persona) {
        this.persona = persona;
    }

    public boolean isInattivo() {
        return inattivo;
    }

    public void setInattivo(boolean inattivo) {
        this.inattivo = inattivo;
    }
}
