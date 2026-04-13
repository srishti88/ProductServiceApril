package com.example.product.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductsDto {
    private Long id;
    private String title;
    private String description;
    private double price;
    private String category;
    private String image;
}
