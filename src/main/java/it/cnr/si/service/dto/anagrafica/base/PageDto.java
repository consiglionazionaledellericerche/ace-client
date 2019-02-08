package it.cnr.si.service.dto.anagrafica.base;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
public class PageDto<T> {

  public List<T> items = new ArrayList<>();
  public Integer count;
  public Integer offset;
  public Integer page;

}
