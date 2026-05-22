package com.elsmasets.backend.dto;

import com.elsmasets.backend.entity.Incidencia;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class IncidenciaDTO {

    private Integer id;
    private String titulo;
    private String descripcion;
    private String tipoNombre;
    private String prioridadNombre;
    private String estadoNombre;
    private String productoNombre;
    private Integer loteId;
    private String usuarioReportaNombre;
    private String usuarioAsignadoNombre;
    private LocalDateTime fechaReporte;
    private LocalDateTime fechaResolucion;
    private String solucion;

    /// Convierte una entidad Incidencia a IncidenciaDTO
    public static IncidenciaDTO fromEntity(Incidencia incidencia) {
        IncidenciaDTO dto = new IncidenciaDTO();
        dto.setId(incidencia.getId());
        dto.setTitulo(incidencia.getTitulo());
        dto.setDescripcion(incidencia.getDescripcion());
        dto.setTipoNombre(incidencia.getTipo().getNombre());
        dto.setPrioridadNombre(incidencia.getPrioridad().getNombre());
        dto.setEstadoNombre(incidencia.getEstado().getNombre());
        dto.setProductoNombre(incidencia.getProducto() != null
                ? incidencia.getProducto().getNombre() : null);
        dto.setLoteId(incidencia.getLote() != null
                ? incidencia.getLote().getId() : null);
        dto.setUsuarioReportaNombre(incidencia.getUsuarioReporta().getNombre()
                + " " + incidencia.getUsuarioReporta().getApellido1());
        dto.setUsuarioAsignadoNombre(incidencia.getUsuarioAsignado() != null
                ? incidencia.getUsuarioAsignado().getNombre()
                + " " + incidencia.getUsuarioAsignado().getApellido1() : null);
        dto.setFechaReporte(incidencia.getFechaReporte());
        dto.setFechaResolucion(incidencia.getFechaResolucion());
        dto.setSolucion(incidencia.getSolucion());
        return dto;
    }
}