package com.devcaleb.Demo_Securty.dto;

import com.devcaleb.Demo_Securty.entities.Product;

public class ProductDTO {

    private Long id;
    private String name;

    public ProductDTO() {
    }

    public ProductDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public ProductDTO(Product entity) {
        id = entity.getId();
        name = entity.getName();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
