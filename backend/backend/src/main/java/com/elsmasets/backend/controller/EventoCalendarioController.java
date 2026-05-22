package com.elsmasets.backend.controller;

import com.elsmasets.backend.dto.EventoCalendarioDTO;
import com.elsmasets.backend.entity.EventoCalendario;
import com.elsmasets.backend.service.EventoCalendarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@RequiredArgsConstructor
public class EventoCalendarioController {

    private final EventoCalendarioService eventoCalendarioService;

    @GetMapping
    public List<EventoCalendarioDTO> obtenerTodos() {
        return eventoCalendarioService.obtenerTodos()
                .stream()
                .map(EventoCalendarioDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventoCalendarioDTO> obtenerPorId(@PathVariable Integer id) {
        return eventoCalendarioService.obtenerPorId(id)
                .map(EventoCalendarioDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/fecha/{fecha}")
    public List<EventoCalendarioDTO> obtenerPorFecha(@PathVariable LocalDate fecha) {
        return eventoCalendarioService.obtenerPorFecha(fecha)
                .stream()
                .map(EventoCalendarioDTO::fromEntity)
                .toList();
    }

    @GetMapping("/rango")
    public List<EventoCalendarioDTO> obtenerPorRangoFechas(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin) {
        return eventoCalendarioService.obtenerPorRangoFechas(inicio, fin)
                .stream()
                .map(EventoCalendarioDTO::fromEntity)
                .toList();
    }

    @PostMapping
    public EventoCalendarioDTO crear(@RequestBody EventoCalendario evento) {
        return EventoCalendarioDTO.fromEntity(eventoCalendarioService.guardar(evento));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventoCalendarioDTO> actualizar(@PathVariable Integer id, @RequestBody EventoCalendario evento) {
        return eventoCalendarioService.obtenerPorId(id)
                .map(existente -> {
                    existente.setTitulo(evento.getTitulo());
                    existente.setDescripcion(evento.getDescripcion());
                    existente.setFechaEvento(evento.getFechaEvento());
                    existente.setHoraInicio(evento.getHoraInicio());
                    existente.setHoraFin(evento.getHoraFin());
                    existente.setTipo(evento.getTipo());
                    return ResponseEntity.ok(EventoCalendarioDTO.fromEntity(
                            eventoCalendarioService.guardar(existente)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return eventoCalendarioService.obtenerPorId(id)
                .map(e -> {
                    eventoCalendarioService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}