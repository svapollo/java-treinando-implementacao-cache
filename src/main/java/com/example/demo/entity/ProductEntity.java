package com.example.demo.entity;

import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Builder
@Data
public class ProductEntity implements Serializable {
    private String sku;
    private BigDecimal price;
    private String description;
}
