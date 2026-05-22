package com.elsmasets.backend.repository;

import com.elsmasets.backend.entity.EstadoLote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoLoteRepository extends JpaRepository<EstadoLote, Integer> {
}