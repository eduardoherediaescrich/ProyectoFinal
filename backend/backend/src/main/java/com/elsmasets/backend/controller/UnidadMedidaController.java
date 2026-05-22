package com.elsmasets.backend.controller;

import com.elsmasets.backend.entity.UnidadMedida;
import com.elsmasets.backend.service.UnidadMedidaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/unidades-medida")
@RequiredArgsConstructor
public class UnidadMedidaController {

    private final UnidadMedidaService unidadMedidaService;

    /// Obtener todas las unidades de medida
    @GetMapping
    public List<UnidadMedida> obtenerTodas() {
        return unidadMedidaService.obtenerTodas();
    }

    /// Obtener unidad por ID
    @GetMapping("/{id}")
    public ResponseEntity<UnidadMedida> obtenerPorId(@PathVariable Integer id) {
        return unidadMedidaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /// Crear nueva unidad de medida
    @PostMapping
    public UnidadMedida crear(@RequestBody UnidadMedida unidad) {
        return unidadMedidaService.guardar(unidad);
    }

    /// Actualizar unidad de medida
    @PutMapping("/{id}")
    public ResponseEntity<UnidadMedida> actualizar(
            @PathVariable Integer id,
            @RequestBody UnidadMedida unidad) {

        return unidadMedidaService.obtenerPorId(id)
                .map(existente -> {
                    existente.setNombre(unidad.getNombre());
                    existente.setAbreviatura(unidad.getAbreviatura());

                    return ResponseEntity.ok(
                            unidadMedidaService.guardar(existente)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /// Eliminar unidad de medida
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {

        return unidadMedidaService.obtenerPorId(id)
                .map(u -> {
                    unidadMedidaService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}