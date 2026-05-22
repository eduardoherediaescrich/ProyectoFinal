package com.elsmasets.backend.dto;

import com.elsmasets.backend.entity.Venta;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class VentaDTO {

    private Integer id;
    private Integer clienteId;
    private String clienteNombre;
    private LocalDate fechaVenta;
    private BigDecimal total;
    private String estadoNombre;
    private String metodoPagoNombre;
    private String usuarioNombre;
    private String observaciones;
    private LocalDateTime fechaCreacion;

    /// Convierte una entidad Venta a VentaDTO
    public static VentaDTO fromEntity(Venta venta) {
        VentaDTO dto = new VentaDTO();
        dto.setId(venta.getId());
        dto.setClienteId(venta.getCliente().getId());
        dto.setClienteNombre(venta.getCliente().getNombre());
        dto.setFechaVenta(venta.getFechaVenta());
        dto.setTotal(venta.getTotal());
        dto.setEstadoNombre(venta.getEstado().getNombre());
        dto.setMetodoPagoNombre(venta.getMetodoPago() != null
                ? venta.getMetodoPago().getNombre() : null);
        dto.setUsuarioNombre(venta.getUsuario().getNombre()
                + " " + venta.getUsuario().getApellido1());
        dto.setObservaciones(venta.getObservaciones());
        dto.setFechaCreacion(venta.getFechaCreacion());
        return dto;
    }
}