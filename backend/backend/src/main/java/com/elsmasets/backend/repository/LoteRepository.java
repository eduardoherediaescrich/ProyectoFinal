package com.elsmasets.backend.repository;

import com.elsmasets.backend.entity.Lote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface LoteRepository extends JpaRepository<Lote, Integer> {
    List<Lote> findByFechaElaboracion(LocalDate fecha);
    List<Lote> findByProductoId(Integer productoId);
    List<Lote> findByEstadoId(Integer estadoId);
}