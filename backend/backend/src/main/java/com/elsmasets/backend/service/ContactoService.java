package com.elsmasets.backend.service;

import com.elsmasets.backend.entity.Contacto;
import com.elsmasets.backend.repository.ContactoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContactoService {

    private final ContactoRepository contactoRepository;

    public List<Contacto> obtenerTodos() {
        return contactoRepository.findAll();
    }

    public List<Contacto> obtenerActivos() {
        return contactoRepository.findByActivoTrue();
    }

    public Optional<Contacto> obtenerPorId(Integer id) {
        return contactoRepository.findById(id);
    }

    public List<Contacto> buscarPorNombre(String nombre) {
        return contactoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public Contacto guardar(Contacto contacto) {
        return contactoRepository.save(contacto);
    }

    public void eliminar(Integer id) {
        contactoRepository.deleteById(id);
    }
}