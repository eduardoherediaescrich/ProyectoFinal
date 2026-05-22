package com.elsmasets.backend.service;

import com.elsmasets.backend.entity.Lote;
import com.elsmasets.backend.repository.LoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoteService {

    private final LoteRepository loteRepository;

    public List<Lote> obtenerTodos() {
        return loteRepository.findAll();
    }

    public Optional<Lote> obtenerPorId(Integer id) {
        return loteRepository.findById(id);
    }

    public List<Lote> obtenerPorFecha(LocalDate fecha) {
        return loteRepository.findByFechaElaboracion(fecha);
    }

    public List<Lote> obtenerPorProducto(Integer productoId) {
        return loteRepository.findByProductoId(productoId);
    }

    public List<Lote> obtenerPorEstado(Integer estadoId) {
        return loteRepository.findByEstadoId(estadoId);
    }

    public Lote guardar(Lote lote) {
        return loteRepository.save(lote);
    }

    public void eliminar(Integer id) {
        loteRepository.deleteById(id);
    }
}