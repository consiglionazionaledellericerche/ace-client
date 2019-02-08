package it.cnr.si.service.dto.anagrafica.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import it.cnr.si.service.dto.anagrafica.enums.GrantPermission;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/**
 * Articolo interessante per fare la fetch della entity. https://stackoverflow.com/questions/42367081/map-a-dto-to-an-entity-retrieved-from-database-if-dto-has-id-using-mapstruct
 *
 * @author alessandro
 */
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BaseDto {

  private Integer id;

  @JsonInclude(JsonInclude.Include.NON_EMPTY)
  private Set<GrantPermission> permissions = new HashSet<>();

}
