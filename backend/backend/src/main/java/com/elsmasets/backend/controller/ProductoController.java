package com.elsmasets.backend.controller;

import com.elsmasets.backend.dto.ProductoDTO;
import com.elsmasets.backend.entity.Producto;
import com.elsmasets.backend.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public List<ProductoDTO> obtenerTodos() {
        return productoService.obtenerTodos()
                .stream()
                .map(ProductoDTO::fromEntity)
                .toList();
    }

    @GetMapping("/activos")
    public List<ProductoDTO> obtenerActivos() {
        return productoService.obtenerActivos()
                .stream()
                .map(ProductoDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> obtenerPorId(@PathVariable Integer id) {
        return productoService.obtenerPorId(id)
                .map(ProductoDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/categoria/{categoriaId}")
    public List<ProductoDTO> obtenerPorCategoria(@PathVariable Integer categoriaId) {
        return productoService.obtenerPorCategoria(categoriaId)
                .stream()
                .map(ProductoDTO::fromEntity)
                .toList();
    }

    @PostMapping
    public ProductoDTO crear(@RequestBody Producto producto) {
        return ProductoDTO.fromEntity(productoService.guardar(producto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizar(@PathVariable Integer id, @RequestBody ProductoDTO dto) {
        return productoService.obtenerPorId(id)
                .map(existente -> {
                    existente.setNombre(dto.getNombre());
                    existente.setDescripcion(dto.getDescripcion());
                    existente.setPrecioVenta(dto.getPrecioVenta());
                    existente.setActivo(dto.getActivo());
                    return ResponseEntity.ok(ProductoDTO.fromEntity(
                            productoService.guardar(existente)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return productoService.obtenerPorId(id)
                .map(p -> {
                    productoService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}