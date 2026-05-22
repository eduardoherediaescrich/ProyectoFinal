package com.elsmasets.backend.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class CompraClienteDTO {

    /// ID del producto
    private Integer productoId;

    /// Nombre del producto
    private String productoNombre;

    /// Nombre de la categoría del producto (LECHE, QUESO, YOGUR, etc.)
    private String categoriaNombre;

    /// Cantidad total comprada por el cliente de este producto
    /// Suma de todas las líneas de detalle_ventas para este cliente y producto
    private java.math.BigDecimal cantidadTotal;

    public CompraClienteDTO(Integer productoId, String productoNombre,
                            String categoriaNombre, java.math.BigDecimal cantidadTotal) {
        this.productoId = productoId;
        this.productoNombre = productoNombre;
        this.categoriaNombre = categoriaNombre;
        this.cantidadTotal = cantidadTotal;
    }
}