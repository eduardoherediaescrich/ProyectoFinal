package com.elsmasets.backend.repository;

import com.elsmasets.backend.entity.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificacionRepository extends JpaRepository<Notificacion, Integer> {
    List<Notificacion> findByUsuarioId(Integer usuarioId);
    List<Notificacion> findByUsuarioIdAndLeidaFalse(Integer usuarioId);
}