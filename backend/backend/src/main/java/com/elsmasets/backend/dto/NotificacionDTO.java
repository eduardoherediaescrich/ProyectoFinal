package com.elsmasets.backend.dto;

import com.elsmasets.backend.entity.Notificacion;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class NotificacionDTO {

    private Integer id;
    private Integer usuarioId;
    private String usuarioNombre;
    private String titulo;
    private String mensaje;
    private String tipoNombre;
    private String prioridadNombre;
    private Boolean leida;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaLectura;

    /// Convierte una entidad Notificacion a NotificacionDTO
    public static NotificacionDTO fromEntity(Notificacion notificacion) {
        NotificacionDTO dto = new NotificacionDTO();
        dto.setId(notificacion.getId());
        dto.setUsuarioId(notificacion.getUsuario().getId());
        dto.setUsuarioNombre(notificacion.getUsuario().getNombre()
                + " " + notificacion.getUsuario().getApellido1());
        dto.setTitulo(notificacion.getTitulo());
        dto.setMensaje(notificacion.getMensaje());
        dto.setTipoNombre(notificacion.getTipo().getNombre());
        dto.setPrioridadNombre(notificacion.getPrioridad().getNombre());
        dto.setLeida(notificacion.getLeida());
        dto.setFechaCreacion(notificacion.getFechaCreacion());
        dto.setFechaLectura(notificacion.getFechaLectura());
        return dto;
    }
}