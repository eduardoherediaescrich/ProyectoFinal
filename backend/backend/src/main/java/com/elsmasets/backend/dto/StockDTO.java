package com.elsmasets.backend.dto;

import com.elsmasets.backend.entity.Stock;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class StockDTO {

    private Integer id;
    private Integer productoId;
    private String productoNombre;
    private BigDecimal cantidadActual;
    private BigDecimal cantidadMinima;
    private String unidadMedidaAbreviatura;
    private LocalDateTime fechaActualizacion;

    /// Convierte una entidad Stock a StockDTO
    public static StockDTO fromEntity(Stock stock) {
        StockDTO dto = new StockDTO();
        dto.setId(stock.getId());
        dto.setProductoId(stock.getProducto().getId());
        dto.setProductoNombre(stock.getProducto().getNombre());
        dto.setCantidadActual(stock.getCantidadActual());
        dto.setCantidadMinima(stock.getCantidadMinima());
        dto.setUnidadMedidaAbreviatura(stock.getUnidadMedida().getAbreviatura());
        dto.setFechaActualizacion(stock.getFechaActualizacion());
        return dto;
    }
}