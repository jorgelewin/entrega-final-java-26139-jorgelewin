package com.techlab.pos.producto.service;

import com.techlab.pos.producto.model.Producto;

import java.util.List;

public interface ProductoService {

    List<Producto> getAll();
    Producto getBy(Long id);
    Producto create(Producto producto);
    Producto updateBy(Long id, Producto producto);
    void deleteBy(Long id);
}
