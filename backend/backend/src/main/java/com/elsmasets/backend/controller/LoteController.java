package com.elsmasets.backend.controller;

import com.elsmasets.backend.dto.LoteDTO;
import com.elsmasets.backend.entity.Lote;
import com.elsmasets.backend.service.LoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/lotes")
@RequiredArgsConstructor
public class LoteController {

    private final LoteService loteService;

    @GetMapping
    public List<LoteDTO> obtenerTodos() {
        return loteService.obtenerTodos()
                .stream()
                .map(LoteDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoteDTO> obtenerPorId(@PathVariable Integer id) {
        return loteService.obtenerPorId(id)
                .map(LoteDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/fecha/{fecha}")
    public List<LoteDTO> obtenerPorFecha(@PathVariable LocalDate fecha) {
        return loteService.obtenerPorFecha(fecha)
                .stream()
                .map(LoteDTO::fromEntity)
                .toList();
    }

    @GetMapping("/producto/{productoId}")
    public List<LoteDTO> obtenerPorProducto(@PathVariable Integer productoId) {
        return loteService.obtenerPorProducto(productoId)
                .stream()
                .map(LoteDTO::fromEntity)
                .toList();
    }

    @GetMapping("/estado/{estadoId}")
    public List<LoteDTO> obtenerPorEstado(@PathVariable Integer estadoId) {
        return loteService.obtenerPorEstado(estadoId)
                .stream()
                .map(LoteDTO::fromEntity)
                .toList();
    }

    @PostMapping
    public LoteDTO crear(@RequestBody Lote lote) {
        return LoteDTO.fromEntity(loteService.guardar(lote));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoteDTO> actualizar(@PathVariable Integer id, @RequestBody Lote lote) {
        return loteService.obtenerPorId(id)
                .map(existente -> {
                    existente.setCantidad(lote.getCantidad());
                    existente.setFechaElaboracion(lote.getFechaElaboracion());
                    existente.setFechaCaducidad(lote.getFechaCaducidad());
                    existente.setUnidadMedida(lote.getUnidadMedida());
                    existente.setEstado(lote.getEstado());
                    existente.setObservaciones(lote.getObservaciones());
                    return ResponseEntity.ok(
                            LoteDTO.fromEntity(loteService.guardar(existente))
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return loteService.obtenerPorId(id)
                .map(l -> {
                    loteService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}