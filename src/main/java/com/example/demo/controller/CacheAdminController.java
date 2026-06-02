package com.example.demo.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/cache")
@RequiredArgsConstructor
@Slf4j
public class CacheAdminController {

    private static final String PRODUCT_CACHE = "product-cache";

    @DeleteMapping("/products")
    @CacheEvict(cacheNames = PRODUCT_CACHE, allEntries = true)
    public ResponseEntity<Void> cleanCache(){
        log.info("Limpando cache '{}'", PRODUCT_CACHE);
        return ResponseEntity.noContent().build();
    }
}
