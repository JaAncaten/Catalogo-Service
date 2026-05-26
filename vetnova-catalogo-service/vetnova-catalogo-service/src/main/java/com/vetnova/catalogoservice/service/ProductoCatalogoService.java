package com.vetnova.catalogoservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vetnova.catalogoservice.model.ProductoCatalogo;
import com.vetnova.catalogoservice.repository.ProductoCatalogoRepository;

@Service
public class ProductoCatalogoService {

    @Autowired
    private ProductoCatalogoRepository productoCatalogoRepository;

    public List<ProductoCatalogo> obtenerProductos() {
        return productoCatalogoRepository.findAll();
    }

    public ProductoCatalogo obtenerProductoPorId(Long id) {
        return productoCatalogoRepository.findById(id).orElse(null);
    }

    public ProductoCatalogo guardarProducto(ProductoCatalogo producto) {
        return productoCatalogoRepository.save(producto);
    }

    public ProductoCatalogo actualizarProducto(Long id, ProductoCatalogo productoActualizado) {
        Optional<ProductoCatalogo> productoExistente = productoCatalogoRepository.findById(id);

        if (productoExistente.isPresent()) {
            ProductoCatalogo producto = productoExistente.get();

            producto.setNombre(productoActualizado.getNombre());
            producto.setDescripcion(productoActualizado.getDescripcion());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setImagenUrl(productoActualizado.getImagenUrl());
            producto.setEstado(productoActualizado.getEstado());
            producto.setCategoriaId(productoActualizado.getCategoriaId());

            return productoCatalogoRepository.save(producto);
        }

        return null;
    }

    public boolean eliminarProducto(Long id) {
        if (productoCatalogoRepository.existsById(id)) {
            productoCatalogoRepository.deleteById(id);
            return true;
        }

        return false;
    }
}