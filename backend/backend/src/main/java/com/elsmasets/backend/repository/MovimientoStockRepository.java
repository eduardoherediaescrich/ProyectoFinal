package com.elsmasets.backend.repository;

import com.elsmasets.backend.entity.MovimientoStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MovimientoStockRepository extends JpaRepository<MovimientoStock, Integer> {
    List<MovimientoStock> findByProductoId(Integer productoId);
    List<MovimientoStock> findByUsuarioId(Integer usuarioId);
}