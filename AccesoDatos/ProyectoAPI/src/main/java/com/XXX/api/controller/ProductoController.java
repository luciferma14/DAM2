package com.XXX.api.controller;

import com.XXX.api.dto.*;
import com.XXX.api.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;


@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // Obtener todos los productos
    @GetMapping
    public List<ProductoDTO> obtenerTodos() {
        return service.obtenerTodos();
    }

    // Obtener un producto por su identificador
    @GetMapping("/{id}")
    public ProductoDTO obtenerPorId(@PathVariable("id") Long id) {
        return service.obtenerPorId(id);
    }

    // Crear un producto
    @PostMapping
    public ResponseEntity<ProductoDTO> crear(@RequestBody ProductoRequestDTO datos) {
        ProductoDTO nuevo = service.crear(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // Actualizar un producto
    @PutMapping("/{id}")
    public ProductoDTO actualizar(@PathVariable("id") Long id, @RequestBody ProductoRequestDTO datos) {
        return service.actualizar(id, datos);
    }

    // Actualizar un producto parcialmente
    @PatchMapping("/{id}")
    public ProductoDTO actualizarParcialmente(@PathVariable("id") Long id, @RequestBody ProductoRequestDTO datos) {
        return service.actualizar(id, datos);
    }

    // Eliminar un producto
    @DeleteMapping("/{id}")
    public Map<String, Long> eliminar(@PathVariable("id") Long id) {
        service.eliminar(id);
        return Map.of("id", id);
    }
}