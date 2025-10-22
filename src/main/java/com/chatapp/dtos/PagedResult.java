package com.chatapp.dtos;

import java.util.List;

public class PagedResult<T> {

    private List<T> items;
    private long totalElements;
    private int page;
    private int size;

    public PagedResult(List<T> items, long totalElements) {
        this.items = items;
        this.totalElements = totalElements;
    }

    public PagedResult(List<T> items, long totalElements, int page, int size) {
        this.items = items;
        this.totalElements = totalElements;
        this.page = page;
        this.size = size;
    }

    public List<T> getItems() {
        return items;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }
}
