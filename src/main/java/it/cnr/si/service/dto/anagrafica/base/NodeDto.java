package it.cnr.si.service.dto.anagrafica.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDto;
import it.cnr.si.service.dto.anagrafica.letture.EntitaOrganizzativaWebDtoForGerarchia;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Un nodo della gerarchia.
 *
 * @author alessandro
 */
public class NodeDto implements INode<NodeDto> {

  @JsonInclude(Include.NON_NULL)
  public Boolean eoPathTop;
  @JsonInclude(Include.NON_NULL)
  public Boolean eoPathBottom;
  @JsonInclude(Include.NON_NULL)
  public Boolean eoNode;
  @JsonInclude(Include.NON_NULL)
  public Boolean eoPath;

  public EntitaOrganizzativaWebDtoForGerarchia entitaOrganizzativa;
  // public NodeDto parent;
  public LocalDate from;
  public LocalDate to;
  public Integer gerarchiaId;
  public boolean figlioGuida;
  public List<NodeDto> children = new ArrayList<>();
  public String gerarchiaLabel;

  @JsonInclude(Include.NON_NULL)
  public Boolean structError;

  @JsonInclude(Include.NON_NULL)
  public Boolean dateError;

  @Override
  public NodeDto getParent() {
    return null;
  }

  @Override
  public List<NodeDto> getChildren() {
    return Collections.unmodifiableList(children);
  }

}

