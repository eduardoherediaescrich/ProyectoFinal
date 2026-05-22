package com.elsmasets.backend.service;

import com.elsmasets.backend.entity.Venta;
import com.elsmasets.backend.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VentaService {

    private final VentaRepository ventaRepository;

    public List<Venta> obtenerTodas() {
        return ventaRepository.findAll();
    }

    public Optional<Venta> obtenerPorId(Integer id) {
        return ventaRepository.findById(id);
    }

    public List<Venta> obtenerPorCliente(Integer clienteId) {
        return ventaRepository.findByClienteId(clienteId);
    }

    public List<Venta> obtenerPorRangoFechas(LocalDate inicio, LocalDate fin) {
        return ventaRepository.findByFechaVentaBetween(inicio, fin);
    }

    public List<Venta> obtenerPorEstado(Integer estadoId) {
        return ventaRepository.findByEstadoId(estadoId);
    }

    public Venta guardar(Venta venta) {
        return ventaRepository.save(venta);
    }

    public void eliminar(Integer id) {
        ventaRepository.deleteById(id);
    }
}