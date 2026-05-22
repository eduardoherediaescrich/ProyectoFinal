package com.elsmasets.backend.repository;

import com.elsmasets.backend.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, Integer> {
    Optional<Stock> findByProductoId(Integer productoId);
    List<Stock> findByCantidadActualLessThanEqual(java.math.BigDecimal cantidad);
}