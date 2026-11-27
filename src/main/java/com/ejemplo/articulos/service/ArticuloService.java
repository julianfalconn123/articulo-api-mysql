package com.ejemplo.articulos.service;

import com.ejemplo.articulos.model.Articulo;
import java.util.List;
import java.util.Optional;

/**
 * Contrato de servicio con las operaciones de negocio para Articulo.
 */
public interface ArticuloService {

    List<Articulo> listarArticulos();

    Optional<Articulo> obtenerArticuloPorId(Long id);

    Articulo guardarArticulo(Articulo articulo);

    Articulo actualizarArticulo(Long id, Articulo articulo);

    void eliminarArticulo(Long id);
}
