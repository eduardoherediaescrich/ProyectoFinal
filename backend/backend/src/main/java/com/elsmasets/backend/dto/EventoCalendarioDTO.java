package com.elsmasets.backend.dto;

import com.elsmasets.backend.entity.EventoCalendario;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
public class EventoCalendarioDTO {

    private Integer id;
    private String titulo;
    private String descripcion;
    private LocalDate fechaEvento;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String tipoNombre;
    private String usuarioCreadorNombre;
    private LocalDateTime fechaCreacion;

    /// Convierte una entidad EventoCalendario a EventoCalendarioDTO
    public static EventoCalendarioDTO fromEntity(EventoCalendario evento) {
        EventoCalendarioDTO dto = new EventoCalendarioDTO();
        dto.setId(evento.getId());
        dto.setTitulo(evento.getTitulo());
        dto.setDescripcion(evento.getDescripcion());
        dto.setFechaEvento(evento.getFechaEvento());
        dto.setHoraInicio(evento.getHoraInicio());
        dto.setHoraFin(evento.getHoraFin());
        dto.setTipoNombre(evento.getTipo().getNombre());
        dto.setUsuarioCreadorNombre(evento.getUsuarioCreador().getNombre()
                + " " + evento.getUsuarioCreador().getApellido1());
        dto.setFechaCreacion(evento.getFechaCreacion());
        return dto;
    }
}