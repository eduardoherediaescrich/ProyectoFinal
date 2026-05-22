package com.elsmasets.backend.dto;

import com.elsmasets.backend.entity.Producto;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ProductoDTO {

    private Integer id;
    private String nombre;
    private String descripcion;
    private String categoriaNombre;
    private BigDecimal precioVenta;
    private String unidadMedidaAbreviatura;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    /// Convierte una entidad Producto a ProductoDTO
    public static ProductoDTO fromEntity(Producto producto) {
        ProductoDTO dto = new ProductoDTO();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setCategoriaNombre(producto.getCategoria().getNombre());
        dto.setPrecioVenta(producto.getPrecioVenta());
        dto.setUnidadMedidaAbreviatura(producto.getUnidadMedida().getAbreviatura());
        dto.setActivo(producto.getActivo());
        dto.setFechaCreacion(producto.getFechaCreacion());
        dto.setFechaActualizacion(producto.getFechaActualizacion());
        return dto;
    }
}