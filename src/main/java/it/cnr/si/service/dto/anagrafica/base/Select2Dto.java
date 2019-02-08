package it.cnr.si.service.dto.anagrafica.base;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class Select2Dto<V extends BaseDto> {

  public List<Select2Item<?>> results = new ArrayList<>();

  @Getter
  public static class Select2Item<V extends BaseDto> {

    public Integer id;
    public String text;
    public V entity;

    // other select2 options
    // public boolean selected;
    // public boolean disabled;

    public Select2Item(Integer id, String text, V entity, boolean renderEntity) {
      this.id = id;
      this.text = text;
      if (renderEntity) {
        this.entity = entity;
      }
    }
  }


}
