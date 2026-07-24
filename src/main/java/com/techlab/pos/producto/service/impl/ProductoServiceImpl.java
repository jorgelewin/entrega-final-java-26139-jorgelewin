package com.techlab.pos.producto.service.impl;

import com.techlab.pos.common.exception.DuplicateResourceException;
import com.techlab.pos.common.exception.ResourceNotFoundException;
import com.techlab.pos.producto.model.Producto;
import com.techlab.pos.producto.repository.ProductoRepository;
import com.techlab.pos.producto.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private ProductoRepository productoRepository;

    public ProductoServiceImpl(@Autowired ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Producto> getAll() {
        return productoRepository.findAll();
    }

    @Override
    public Producto getBy(Long id) {
        Optional<Producto> producto = productoRepository.findById(id);

        if (producto.isEmpty()) {

            throw new ResourceNotFoundException("Producto con id: " + id + " no encontrado.");
        }

        return producto.get();
    }

    @Override
    public Producto create(Producto producto) {

        //Validador de nombre unico.
        if (producto.getNombre() != null && !producto.getNombre().isBlank()){
            if (productoRepository.existsByNombreIgnoreCase(producto.getNombre())){
                throw new DuplicateResourceException("Producto con nombre: " + producto.getNombre() + " ya existe.");
            }
        }

        return productoRepository.save(producto);
    }

    @Override
    public Producto updateBy(Long id, Producto producto) {
        Optional<Producto> productoEncontrado = productoRepository.findById(id);

        if (productoEncontrado.isEmpty()) {

            throw new ResourceNotFoundException("Producto con id: " + id + " no encontrado.");
        }

        //Validador de nombre unico.
        String nuevoNombre = producto.getNombre();
        if (nuevoNombre != null && !nuevoNombre.isBlank()){
            productoRepository.findByNombreIgnoreCase(nuevoNombre)
                    .ifPresent(p -> {
                        if (!p.getId().equals(id)) {
                            throw new DuplicateResourceException("Producto con nombre: " + nuevoNombre + " ya existe.");
                        }
                    });
            productoEncontrado.get().setNombre(nuevoNombre);
        }

        productoEncontrado.get().setDescripcion(producto.getDescripcion());
        productoEncontrado.get().setPrecio(producto.getPrecio());
        productoEncontrado.get().setUrlImagen(producto.getUrlImagen());

        return productoRepository.save(productoEncontrado.get());
    }

    @Override
    public void deleteBy(Long id) {
        Optional<Producto> producto = productoRepository.findById(id);

        if (producto.isEmpty()) {

            throw new ResourceNotFoundException("Producto con id: " + id + " no encontrado.");
        }

        productoRepository.deleteById(id);

    }
}
