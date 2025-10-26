package com.shopapp.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductDto {
    private Long id;
    private String name;
    private BigDecimal price;
    private Integer availabilityQty;
    private Long categoryId;
}
