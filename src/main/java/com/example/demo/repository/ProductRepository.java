package com.example.demo.repository;

import com.example.demo.entity.ProductEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@Slf4j
public class ProductRepository {

    public List<ProductEntity> listAll(){
        log.info("Classe:ProductRepository | metodo:listAll");

        final ProductEntity product0 = ProductEntity.builder()
                .sku("0123")
                .price(new BigDecimal("13.33"))
                .description("Product 0")
                .build();

        final ProductEntity product1 = ProductEntity.builder()
                .sku("1234")
                .price(new BigDecimal("19.99"))
                .description("Product 1")
                .build();

        return List.of(product0, product1);
    }
}
