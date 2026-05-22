package com.elsmasets.backend.controller;

import com.elsmasets.backend.dto.ClienteDTO;
import com.elsmasets.backend.entity.Cliente;
import com.elsmasets.backend.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.elsmasets.backend.dto.CompraClienteDTO;


@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping
    public List<ClienteDTO> obtenerTodos() {
        return clienteService.obtenerTodos()
                .stream()
                .map(ClienteDTO::fromEntity)
                .toList();
    }

    @GetMapping("/activos")
    public List<ClienteDTO> obtenerActivos() {
        return clienteService.obtenerActivos()
                .stream()
                .map(ClienteDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> obtenerPorId(@PathVariable Integer id) {
        return clienteService.obtenerPorId(id)
                .map(ClienteDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public List<ClienteDTO> buscarPorNombre(@RequestParam String nombre) {
        return clienteService.buscarPorNombre(nombre)
                .stream()
                .map(ClienteDTO::fromEntity)
                .toList();
    }

    @GetMapping("/tipo/{tipoClienteId}")
    public List<ClienteDTO> obtenerPorTipo(@PathVariable Integer tipoClienteId) {
        return clienteService.obtenerPorTipo(tipoClienteId)
                .stream()
                .map(ClienteDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}/compras")
    public List<CompraClienteDTO> obtenerComprasPorCliente(@PathVariable Integer id) {
        return clienteService.obtenerComprasPorCliente(id);
    }

    @PostMapping
    public ClienteDTO crear(@RequestBody Cliente cliente) {
        return ClienteDTO.fromEntity(clienteService.guardar(cliente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> actualizar(@PathVariable Integer id, @RequestBody Cliente cliente) {
        return clienteService.obtenerPorId(id)
                .map(existente -> {
                    existente.setNombre(cliente.getNombre());
                    existente.setCifNif(cliente.getCifNif());
                    existente.setEmail(cliente.getEmail());
                    existente.setTelefono(cliente.getTelefono());
                    existente.setCalle(cliente.getCalle());
                    existente.setNumero(cliente.getNumero());
                    existente.setPuerta(cliente.getPuerta());
                    existente.setCodigoPostal(cliente.getCodigoPostal());
                    existente.setMunicipio(cliente.getMunicipio());
                    existente.setTipoCliente(cliente.getTipoCliente());
                    existente.setActivo(cliente.getActivo());
                    return ResponseEntity.ok(ClienteDTO.fromEntity(
                            clienteService.guardar(existente)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return clienteService.obtenerPorId(id)
                .map(c -> {
                    clienteService.eliminar(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}