package it.cnr.si.service.dto.anagrafica.base;

import java.util.ArrayList;
import java.util.List;

public class Select2Dto<V extends BaseDto> {

    public List<Select2Item<V>> results = new ArrayList<>();

}
