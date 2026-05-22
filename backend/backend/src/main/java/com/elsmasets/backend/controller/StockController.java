package com.elsmasets.backend.controller;

import com.elsmasets.backend.dto.StockDTO;
import com.elsmasets.backend.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.elsmasets.backend.entity.Stock;

@RestController
@RequestMapping("/api/stock")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping
    public List<StockDTO> obtenerTodos() {
        return stockService.obtenerTodos()
                .stream()
                .map(StockDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockDTO> obtenerPorId(@PathVariable Integer id) {
        return stockService.obtenerPorId(id)
                .map(StockDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/producto/{productoId}")
    public ResponseEntity<StockDTO> obtenerPorProducto(@PathVariable Integer productoId) {
        return stockService.obtenerPorProducto(productoId)
                .map(StockDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/bajo-minimo")
    public List<StockDTO> obtenerStockBajoMinimo() {
        return stockService.obtenerStockBajoMinimo()
                .stream()
                .map(StockDTO::fromEntity)
                .toList();
    }

    @PostMapping
    public StockDTO crear(@RequestBody Stock stock) {
        return StockDTO.fromEntity(stockService.guardar(stock));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockDTO> actualizar(@PathVariable Integer id, @RequestBody Stock stock) {
        return stockService.obtenerPorId(id)
                .map(existente -> {
                    existente.setCantidadActual(stock.getCantidadActual());
                    existente.setCantidadMinima(stock.getCantidadMinima());
                    return ResponseEntity.ok(StockDTO.fromEntity(
                            stockService.guardar(existente)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return stockService.obtenerPorId(id)
                .map(s -> {
                    stockService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}