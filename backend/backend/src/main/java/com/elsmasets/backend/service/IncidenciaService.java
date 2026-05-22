package com.elsmasets.backend.service;

import com.elsmasets.backend.entity.Incidencia;
import com.elsmasets.backend.repository.IncidenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class IncidenciaService {

    private final IncidenciaRepository incidenciaRepository;

    public List<Incidencia> obtenerTodas() {
        return incidenciaRepository.findAll();
    }

    public Optional<Incidencia> obtenerPorId(Integer id) {
        return incidenciaRepository.findById(id);
    }

    public List<Incidencia> obtenerPorEstado(Integer estadoId) {
        return incidenciaRepository.findByEstadoId(estadoId);
    }

    public List<Incidencia> obtenerPorPrioridad(Integer prioridadId) {
        return incidenciaRepository.findByPrioridadId(prioridadId);
    }

    public List<Incidencia> obtenerAsignadasA(Integer usuarioId) {
        return incidenciaRepository.findByUsuarioAsignadoId(usuarioId);
    }

    public Incidencia guardar(Incidencia incidencia) {
        return incidenciaRepository.save(incidencia);
    }

    public void eliminar(Integer id) {
        incidenciaRepository.deleteById(id);
    }
}