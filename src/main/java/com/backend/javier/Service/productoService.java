package com.backend.javier.Service;

import com.backend.javier.models.Producto;

import java.util.List;

public interface productoService {
    List<Long> findAll();
    Producto findById(Long id);
    Producto findByNombre(String nombre);
    Producto deleteById(Long id);
    Producto save(Producto producto);

}
