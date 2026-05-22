package com.elsmasets.backend.repository;

import com.elsmasets.backend.entity.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Integer> {
    List<Contacto> findByActivoTrue();
    List<Contacto> findByNombreContainingIgnoreCase(String nombre);
    List<Contacto> findByTipoId(Integer tipoId);
}