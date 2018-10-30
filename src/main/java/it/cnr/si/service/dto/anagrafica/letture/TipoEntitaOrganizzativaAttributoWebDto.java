package it.cnr.si.service.dto.anagrafica.letture;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;
import it.cnr.si.service.dto.anagrafica.enums.TipoAttributo;

import java.util.HashSet;
import java.util.Set;

public class TipoEntitaOrganizzativaAttributoWebDto  {
    private Integer id;

    @JsonSerialize(include = JsonSerialize.Inclusion.NON_EMPTY)
    private Set<GrantPermission> permissions = new HashSet();  private String nome;

    private TipoAttributo tipo;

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

    public TipoAttributo getTipo() {
        return tipo;
    }

    public void setTipo(TipoAttributo tipo) {
        this.tipo = tipo;
    }
}
