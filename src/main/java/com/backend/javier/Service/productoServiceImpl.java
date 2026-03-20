package com.backend.javier.Service;

import com.backend.javier.Repository.productoRepository;
import com.backend.javier.models.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class productoServiceImpl implements productoService{

    @Autowired
    private productoRepository productoRepository;

    @Override
    public List<Long> findAll() {
        return this.productoRepository.findAll();
    }

    @Override
    public Producto findById(Long id) {
        return this.productoRepository.findById(id);
    }

    @Override
    public Producto findByNombre(String nombre) {
        return this.productoRepository.findByNombre(nombre);
    }

    @Override
    public Producto deleteById(Long id) {
        return this.productoRepository.deleteById(id);
    }

    @Override
    public Producto save(Producto producto) {
        return this.productoRepository.save(producto);
    }
}
