package com.elsmasets.backend.controller;

import com.elsmasets.backend.dto.IncidenciaDTO;
import com.elsmasets.backend.entity.Incidencia;
import com.elsmasets.backend.service.IncidenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/incidencias")
@RequiredArgsConstructor
public class IncidenciaController {

    private final IncidenciaService incidenciaService;

    @GetMapping
    public List<IncidenciaDTO> obtenerTodas() {
        return incidenciaService.obtenerTodas()
                .stream()
                .map(IncidenciaDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<IncidenciaDTO> obtenerPorId(@PathVariable Integer id) {
        return incidenciaService.obtenerPorId(id)
                .map(IncidenciaDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/estado/{estadoId}")
    public List<IncidenciaDTO> obtenerPorEstado(@PathVariable Integer estadoId) {
        return incidenciaService.obtenerPorEstado(estadoId)
                .stream()
                .map(IncidenciaDTO::fromEntity)
                .toList();
    }

    @GetMapping("/prioridad/{prioridadId}")
    public List<IncidenciaDTO> obtenerPorPrioridad(@PathVariable Integer prioridadId) {
        return incidenciaService.obtenerPorPrioridad(prioridadId)
                .stream()
                .map(IncidenciaDTO::fromEntity)
                .toList();
    }

    @GetMapping("/asignadas/{usuarioId}")
    public List<IncidenciaDTO> obtenerAsignadasA(@PathVariable Integer usuarioId) {
        return incidenciaService.obtenerAsignadasA(usuarioId)
                .stream()
                .map(IncidenciaDTO::fromEntity)
                .toList();
    }

    @PostMapping
    public IncidenciaDTO crear(@RequestBody Incidencia incidencia) {
        /// Asigna la fecha de reporte automáticamente si no viene informada
        if (incidencia.getFechaReporte() == null) {
            incidencia.setFechaReporte(java.time.LocalDateTime.now());
        }
        return IncidenciaDTO.fromEntity(incidenciaService.guardar(incidencia));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IncidenciaDTO> actualizar(@PathVariable Integer id, @RequestBody Incidencia incidencia) {
        return incidenciaService.obtenerPorId(id)
                .map(existente -> {
                    /// Solo actualiza los campos que vienen informados (no null)
                    if (incidencia.getTitulo() != null)
                        existente.setTitulo(incidencia.getTitulo());
                    if (incidencia.getDescripcion() != null)
                        existente.setDescripcion(incidencia.getDescripcion());
                    if (incidencia.getTipo() != null)
                        existente.setTipo(incidencia.getTipo());
                    if (incidencia.getPrioridad() != null)
                        existente.setPrioridad(incidencia.getPrioridad());
                    if (incidencia.getEstado() != null)
                        existente.setEstado(incidencia.getEstado());
                    if (incidencia.getProducto() != null)
                        existente.setProducto(incidencia.getProducto());
                    if (incidencia.getLote() != null)
                        existente.setLote(incidencia.getLote());
                    if (incidencia.getUsuarioAsignado() != null)
                        existente.setUsuarioAsignado(incidencia.getUsuarioAsignado());
                    if (incidencia.getFechaResolucion() != null)
                        existente.setFechaResolucion(incidencia.getFechaResolucion());
                    if (incidencia.getSolucion() != null)
                        existente.setSolucion(incidencia.getSolucion());
                    return ResponseEntity.ok(IncidenciaDTO.fromEntity(
                            incidenciaService.guardar(existente)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return incidenciaService.obtenerPorId(id)
                .map(i -> {
                    incidenciaService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}