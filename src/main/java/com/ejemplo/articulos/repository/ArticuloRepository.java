package com.ejemplo.articulos.repository;

import com.ejemplo.articulos.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para la gestión de persistencia de la entidad Articulo.
 */
@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Long> {
}
