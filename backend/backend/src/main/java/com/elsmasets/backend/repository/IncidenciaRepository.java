package com.elsmasets.backend.repository;

import com.elsmasets.backend.entity.Incidencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IncidenciaRepository extends JpaRepository<Incidencia, Integer> {
    List<Incidencia> findByEstadoId(Integer estadoId);
    List<Incidencia> findByPrioridadId(Integer prioridadId);
    List<Incidencia> findByUsuarioAsignadoId(Integer usuarioId);
    List<Incidencia> findByUsuarioReportaId(Integer usuarioId);
}