package com.elsmasets.backend.repository;

import com.elsmasets.backend.dto.CompraClienteDTO;
import com.elsmasets.backend.entity.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Integer> {

    List<DetalleVenta> findByVentaId(Integer ventaId);

    List<DetalleVenta> findByProductoId(Integer productoId);

    /// Devuelve las compras agrupadas por producto para un cliente específico
    /// Suma la cantidad de todas las líneas de detalle_ventas del cliente
    /// y las ordena de mayor a menor cantidad total comprada
    @Query("SELECT new com.elsmasets.backend.dto.CompraClienteDTO(" +
            "dv.producto.id, dv.producto.nombre, dv.producto.categoria.nombre, " +
            "SUM(dv.cantidad)) " +
            "FROM DetalleVenta dv " +
            "JOIN dv.producto p " +
            "JOIN p.categoria c " +
            "WHERE dv.venta.cliente.id = :clienteId " +
            "GROUP BY p.id, p.nombre, c.nombre " +
            "ORDER BY SUM(dv.cantidad) DESC")
    List<CompraClienteDTO> findComprasPorCliente(@Param("clienteId") Integer clienteId);
}