package com.elsmasets.backend.service;

import com.elsmasets.backend.entity.EstadoLote;
import com.elsmasets.backend.repository.EstadoLoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EstadoLoteService {

    private final EstadoLoteRepository estadoLoteRepository;

    public List<EstadoLote> obtenerTodos() {
        return estadoLoteRepository.findAll();
    }

    public Optional<EstadoLote> obtenerPorId(Integer id) {
        return estadoLoteRepository.findById(id);
    }

    public EstadoLote guardar(EstadoLote estado) {
        return estadoLoteRepository.save(estado);
    }

    public void eliminar(Integer id) {
        estadoLoteRepository.deleteById(id);
    }
}