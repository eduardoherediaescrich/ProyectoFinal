package com.elsmasets.backend.service;

import com.elsmasets.backend.entity.UnidadMedida;
import com.elsmasets.backend.repository.UnidadMedidaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UnidadMedidaService {

    private final UnidadMedidaRepository unidadMedidaRepository;

    public List<UnidadMedida> obtenerTodas() {
        return unidadMedidaRepository.findAll();
    }

    public Optional<UnidadMedida> obtenerPorId(Integer id) {
        return unidadMedidaRepository.findById(id);
    }

    public UnidadMedida guardar(UnidadMedida unidad) {
        return unidadMedidaRepository.save(unidad);
    }

    public void eliminar(Integer id) {
        unidadMedidaRepository.deleteById(id);
    }
}