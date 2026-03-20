package com.backend.javier.Repository;

import com.backend.javier.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface productoRepository extends JpaRepository<Long , Producto> {

    Producto findById(Long id);

    Producto findByNombre(String nombre);

    Producto deleteById(Long id);

    Producto save(Producto producto);
}
