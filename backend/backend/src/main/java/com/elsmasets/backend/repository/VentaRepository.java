package com.elsmasets.backend.repository;

import com.elsmasets.backend.entity.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {
    List<Venta> findByClienteId(Integer clienteId);
    List<Venta> findByFechaVentaBetween(LocalDate inicio, LocalDate fin);
    List<Venta> findByEstadoId(Integer estadoId);
}