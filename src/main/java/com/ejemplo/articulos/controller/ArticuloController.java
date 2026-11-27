package com.ejemplo.articulos.controller;

import com.ejemplo.articulos.model.Articulo;
import com.ejemplo.articulos.service.ArticuloService;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST encargado de exponer los endpoints bajo /api/articulos.
 */
@RestController
@RequestMapping("/api/articulos")
@CrossOrigin(origins = "*")
public class ArticuloController {

    // Referencia inmutable a la capa de servicio inyectada por constructor
    private final ArticuloService articuloService;

    @Autowired
    public ArticuloController(ArticuloService servicioDeArticulos) {
        this.articuloService = servicioDeArticulos;
    }

    /**
     * Endpoint GET /api/articulos: recupera el catálogo completo de artículos.
     */
    @GetMapping
    public List<Articulo> listar() {
        return this.articuloService.listarArticulos();
    }

    /**
     * Endpoint GET /api/articulos/{id}: busca un artículo específico por su clave primaria.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Articulo> obtenerPorId(@PathVariable Long id) {
        Optional<Articulo> resultadoBusqueda = this.articuloService.obtenerArticuloPorId(id);
        if (resultadoBusqueda.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resultadoBusqueda.get());
    }

    /**
     * Endpoint POST /api/articulos: registra un nuevo artículo enviado en el cuerpo JSON.
     */
    @PostMapping
    public Articulo crear(@RequestBody Articulo articulo) {
        return this.articuloService.guardarArticulo(articulo);
    }

    /**
     * Endpoint PUT /api/articulos/{id}: modifica un artículo existente tras validar su presencia.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Articulo> actualizar(@PathVariable Long id, @RequestBody Articulo articulo) {
        Optional<Articulo> registroActual = this.articuloService.obtenerArticuloPorId(id);
        if (registroActual.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Articulo registroModificado = this.articuloService.actualizarArticulo(id, articulo);
        return ResponseEntity.ok(registroModificado);
    }

    /**
     * Endpoint DELETE /api/articulos/{id}: borra un artículo por ID devolviendo 204 o 404.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Articulo> registroParaBorrar = this.articuloService.obtenerArticuloPorId(id);
        if (registroParaBorrar.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        this.articuloService.eliminarArticulo(id);
        return ResponseEntity.noContent().build();
    }
}
