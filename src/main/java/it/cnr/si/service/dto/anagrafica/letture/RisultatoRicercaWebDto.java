package it.cnr.si.service.dto.anagrafica.letture;

import java.util.List;

public class RisultatoRicercaWebDto<C extends Object> {

    private int count;
    private List<C> items;

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public List<C> getItems() {
        return items;
    }

    public void setItems(List<C> items) {
        this.items = items;
    }
}
