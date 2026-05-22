package com.elsmasets.backend.dto;

import com.elsmasets.backend.entity.Lote;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class LoteDTO {

    private Integer id;
    private Integer productoId;
    private String productoNombre;
    private BigDecimal cantidad;
    private String unidadMedidaAbreviatura;
    private LocalDate fechaElaboracion;
    private LocalDate fechaCaducidad;
    private String estadoNombre;
    private String usuarioCreadorNombre;
    private String observaciones;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    /// Convierte una entidad Lote a LoteDTO
    public static LoteDTO fromEntity(Lote lote) {
        LoteDTO dto = new LoteDTO();
        dto.setId(lote.getId());
        dto.setProductoId(lote.getProducto().getId());
        dto.setProductoNombre(lote.getProducto().getNombre());
        dto.setCantidad(lote.getCantidad());
        dto.setUnidadMedidaAbreviatura(lote.getUnidadMedida().getAbreviatura());
        dto.setFechaElaboracion(lote.getFechaElaboracion());
        dto.setFechaCaducidad(lote.getFechaCaducidad());
        dto.setEstadoNombre(lote.getEstado().getNombre());
        dto.setUsuarioCreadorNombre(lote.getUsuarioCreador().getNombre()
                + " " + lote.getUsuarioCreador().getApellido1());
        dto.setObservaciones(lote.getObservaciones());
        dto.setFechaCreacion(lote.getFechaCreacion());
        dto.setFechaActualizacion(lote.getFechaActualizacion());
        return dto;
    }
}