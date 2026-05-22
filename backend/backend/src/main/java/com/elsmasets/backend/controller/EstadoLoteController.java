package com.elsmasets.backend.controller;

import com.elsmasets.backend.entity.EstadoLote;
import com.elsmasets.backend.service.EstadoLoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estados-lote")
@RequiredArgsConstructor
public class EstadoLoteController {

    private final EstadoLoteService estadoLoteService;

    /// Obtener todos los estados de lote
    @GetMapping
    public List<EstadoLote> obtenerTodos() {
        return estadoLoteService.obtenerTodos();
    }

    /// Obtener estado por ID
    @GetMapping("/{id}")
    public ResponseEntity<EstadoLote> obtenerPorId(@PathVariable Integer id) {
        return estadoLoteService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /// Crear nuevo estado de lote
    @PostMapping
    public EstadoLote crear(@RequestBody EstadoLote estado) {
        return estadoLoteService.guardar(estado);
    }

    /// Actualizar estado de lote
    @PutMapping("/{id}")
    public ResponseEntity<EstadoLote> actualizar(
            @PathVariable Integer id,
            @RequestBody EstadoLote estado) {

        return estadoLoteService.obtenerPorId(id)
                .map(existente -> {
                    existente.setNombre(estado.getNombre());
                    existente.setDescripcion(estado.getDescripcion());

                    return ResponseEntity.ok(
                            estadoLoteService.guardar(existente)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /// Eliminar estado de lote
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {

        return estadoLoteService.obtenerPorId(id)
                .map(e -> {
                    estadoLoteService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}