package com.elsmasets.backend.controller;

import com.elsmasets.backend.dto.ContactoDTO;
import com.elsmasets.backend.entity.Contacto;
import com.elsmasets.backend.service.ContactoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contactos")
@RequiredArgsConstructor
public class ContactoController {

    private final ContactoService contactoService;

    @GetMapping
    public List<ContactoDTO> obtenerTodos() {
        return contactoService.obtenerTodos()
                .stream()
                .map(ContactoDTO::fromEntity)
                .toList();
    }

    @GetMapping("/activos")
    public List<ContactoDTO> obtenerActivos() {
        return contactoService.obtenerActivos()
                .stream()
                .map(ContactoDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactoDTO> obtenerPorId(@PathVariable Integer id) {
        return contactoService.obtenerPorId(id)
                .map(ContactoDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public List<ContactoDTO> buscarPorNombre(@RequestParam String nombre) {
        return contactoService.buscarPorNombre(nombre)
                .stream()
                .map(ContactoDTO::fromEntity)
                .toList();
    }

    @PostMapping
    public ContactoDTO crear(@RequestBody Contacto contacto) {
        return ContactoDTO.fromEntity(contactoService.guardar(contacto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactoDTO> actualizar(@PathVariable Integer id, @RequestBody Contacto contacto) {
        return contactoService.obtenerPorId(id)
                .map(existente -> {
                    existente.setNombre(contacto.getNombre());
                    existente.setCargo(contacto.getCargo());
                    existente.setEmail(contacto.getEmail());
                    existente.setTelefono(contacto.getTelefono());
                    existente.setTipo(contacto.getTipo());
                    existente.setEmpresa(contacto.getEmpresa());
                    existente.setObservaciones(contacto.getObservaciones());
                    existente.setActivo(contacto.getActivo());
                    return ResponseEntity.ok(ContactoDTO.fromEntity(
                            contactoService.guardar(existente)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return contactoService.obtenerPorId(id)
                .map(c -> {
                    contactoService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}