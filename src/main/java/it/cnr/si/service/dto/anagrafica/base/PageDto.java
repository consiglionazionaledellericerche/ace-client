package it.cnr.si.service.dto.anagrafica.base;


import java.util.List;

public class PageDto<T> {

    public List<T> items;
    public Integer count;
    public Integer offset;
    public Integer page;

    public List<T> getItems() {
        return items;
    }

    public void setItems(List<T> items) {
        this.items = items;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public static <T> PageDto<T> build(List<T> items,
                                       Integer page, Integer offset, Integer count) {
        if (page == null || offset == null) {
            page = 0;
            offset = count;
        }
        PageDto<T> pageDto = new PageDto<T>();
        pageDto.setItems(items);
        pageDto.setCount(count);
        pageDto.setPage(page);
        pageDto.setOffset(offset);
        return pageDto;
    }

}
