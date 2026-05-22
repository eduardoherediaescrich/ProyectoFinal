package com.elsmasets.backend.repository;

import com.elsmasets.backend.entity.EventoCalendario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventoCalendarioRepository extends JpaRepository<EventoCalendario, Integer> {
    List<EventoCalendario> findByFechaEvento(LocalDate fecha);
    List<EventoCalendario> findByFechaEventoBetween(LocalDate inicio, LocalDate fin);
    List<EventoCalendario> findByTipoId(Integer tipoId);
}