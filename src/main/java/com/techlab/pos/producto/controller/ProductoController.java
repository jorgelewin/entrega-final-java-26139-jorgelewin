package com.techlab.pos.producto.controller;

import com.techlab.pos.producto.model.Producto;
import com.techlab.pos.producto.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private ProductoService productoService;

    public ProductoController(@Autowired ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> getAll() {
        return productoService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> getBy(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.getBy(id));
    }

    @PostMapping
    public ResponseEntity<Producto> create(@Valid @RequestBody Producto producto) {
        return new ResponseEntity<>(productoService.create(producto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateBy(@PathVariable Long id, @Valid @RequestBody Producto producto) {
        return new ResponseEntity<>(productoService.updateBy(id, producto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBy(@PathVariable Long id) {
        productoService.deleteBy(id);
        return ResponseEntity.ok("Producto eliminado correctamente.");
    }

}
