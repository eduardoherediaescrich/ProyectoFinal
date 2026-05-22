package com.elsmasets.backend.service;

import com.elsmasets.backend.entity.EventoCalendario;
import com.elsmasets.backend.repository.EventoCalendarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventoCalendarioService {

    private final EventoCalendarioRepository eventoCalendarioRepository;

    public List<EventoCalendario> obtenerTodos() {
        return eventoCalendarioRepository.findAll();
    }

    public Optional<EventoCalendario> obtenerPorId(Integer id) {
        return eventoCalendarioRepository.findById(id);
    }

    public List<EventoCalendario> obtenerPorFecha(LocalDate fecha) {
        return eventoCalendarioRepository.findByFechaEvento(fecha);
    }

    public List<EventoCalendario> obtenerPorRangoFechas(LocalDate inicio, LocalDate fin) {
        return eventoCalendarioRepository.findByFechaEventoBetween(inicio, fin);
    }

    public EventoCalendario guardar(EventoCalendario evento) {
        return eventoCalendarioRepository.save(evento);
    }

    public void eliminar(Integer id) {
        eventoCalendarioRepository.deleteById(id);
    }
}