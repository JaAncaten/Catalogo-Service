package com.vetnova.catalogoservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vetnova.catalogoservice.model.ProductoCatalogo;

public interface ProductoCatalogoRepository extends JpaRepository<ProductoCatalogo, Long> {

}