package com.elsmasets.backend.controller;

import com.elsmasets.backend.dto.VentaDTO;
import com.elsmasets.backend.entity.Venta;
import com.elsmasets.backend.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
@RequiredArgsConstructor
public class VentaController {

    private final VentaService ventaService;

    @GetMapping
    public List<VentaDTO> obtenerTodas() {
        return ventaService.obtenerTodas()
                .stream()
                .map(VentaDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaDTO> obtenerPorId(@PathVariable Integer id) {
        return ventaService.obtenerPorId(id)
                .map(VentaDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{clienteId}")
    public List<VentaDTO> obtenerPorCliente(@PathVariable Integer clienteId) {
        return ventaService.obtenerPorCliente(clienteId)
                .stream()
                .map(VentaDTO::fromEntity)
                .toList();
    }

    @GetMapping("/rango")
    public List<VentaDTO> obtenerPorRangoFechas(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin) {
        return ventaService.obtenerPorRangoFechas(inicio, fin)
                .stream()
                .map(VentaDTO::fromEntity)
                .toList();
    }

    @GetMapping("/estado/{estadoId}")
    public List<VentaDTO> obtenerPorEstado(@PathVariable Integer estadoId) {
        return ventaService.obtenerPorEstado(estadoId)
                .stream()
                .map(VentaDTO::fromEntity)
                .toList();
    }

    @PostMapping
    public VentaDTO crear(@RequestBody Venta venta) {
        return VentaDTO.fromEntity(ventaService.guardar(venta));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VentaDTO> actualizar(@PathVariable Integer id, @RequestBody Venta venta) {
        return ventaService.obtenerPorId(id)
                .map(existente -> {
                    existente.setCliente(venta.getCliente());
                    existente.setFechaVenta(venta.getFechaVenta());
                    existente.setTotal(venta.getTotal());
                    existente.setEstado(venta.getEstado());
                    existente.setMetodoPago(venta.getMetodoPago());
                    existente.setObservaciones(venta.getObservaciones());
                    return ResponseEntity.ok(VentaDTO.fromEntity(
                            ventaService.guardar(existente)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return ventaService.obtenerPorId(id)
                .map(v -> {
                    ventaService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}