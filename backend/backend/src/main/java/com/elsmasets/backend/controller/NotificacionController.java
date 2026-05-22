package com.elsmasets.backend.controller;

import com.elsmasets.backend.dto.NotificacionDTO;
import com.elsmasets.backend.entity.Notificacion;
import com.elsmasets.backend.service.NotificacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
public class NotificacionController {

    private final NotificacionService notificacionService;

    @GetMapping("/usuario/{usuarioId}")
    public List<NotificacionDTO> obtenerPorUsuario(@PathVariable Integer usuarioId) {
        return notificacionService.obtenerPorUsuario(usuarioId)
                .stream()
                .map(NotificacionDTO::fromEntity)
                .toList();
    }

    @GetMapping("/usuario/{usuarioId}/no-leidas")
    public List<NotificacionDTO> obtenerNoLeidas(@PathVariable Integer usuarioId) {
        return notificacionService.obtenerNoLeidasPorUsuario(usuarioId)
                .stream()
                .map(NotificacionDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotificacionDTO> obtenerPorId(@PathVariable Integer id) {
        return notificacionService.obtenerPorId(id)
                .map(NotificacionDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public NotificacionDTO crear(@RequestBody Notificacion notificacion) {
        return NotificacionDTO.fromEntity(notificacionService.guardar(notificacion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotificacionDTO> actualizar(@PathVariable Integer id, @RequestBody Notificacion notificacion) {
        return notificacionService.obtenerPorId(id)
                .map(existente -> {
                    existente.setTitulo(notificacion.getTitulo());
                    existente.setMensaje(notificacion.getMensaje());
                    existente.setLeida(notificacion.getLeida());
                    existente.setFechaLectura(notificacion.getFechaLectura());
                    return ResponseEntity.ok(NotificacionDTO.fromEntity(
                            notificacionService.guardar(existente)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return notificacionService.obtenerPorId(id)
                .map(n -> {
                    notificacionService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}