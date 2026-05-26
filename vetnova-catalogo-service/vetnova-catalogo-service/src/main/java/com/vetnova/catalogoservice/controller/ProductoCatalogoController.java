package com.vetnova.catalogoservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vetnova.catalogoservice.model.ProductoCatalogo;
import com.vetnova.catalogoservice.service.ProductoCatalogoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoCatalogoController {

    @Autowired
    private ProductoCatalogoService productoCatalogoService;

    @GetMapping
    public List<ProductoCatalogo> obtenerProductos() {
        return productoCatalogoService.obtenerProductos();
    }

    @GetMapping("/{id}")
    public ProductoCatalogo obtenerProductoPorId(@PathVariable Long id) {
        return productoCatalogoService.obtenerProductoPorId(id);
    }

    @PostMapping
    public ProductoCatalogo guardarProducto(@RequestBody ProductoCatalogo producto) {
        return productoCatalogoService.guardarProducto(producto);
    }

    @PutMapping("/{id}")
    public ProductoCatalogo actualizarProducto(@PathVariable Long id,
                                               @RequestBody ProductoCatalogo producto) {
        return productoCatalogoService.actualizarProducto(id, producto);
    }

    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        boolean eliminado = productoCatalogoService.eliminarProducto(id);

        if (eliminado) {
            return "Producto eliminado correctamente";
        }

        return "Producto no encontrado";
    }
}