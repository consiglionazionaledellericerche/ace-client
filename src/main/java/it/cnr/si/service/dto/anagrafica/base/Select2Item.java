package it.cnr.si.service.dto.anagrafica.base;

import lombok.Getter;

@Getter
public class Select2Item <V extends BaseDto> {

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