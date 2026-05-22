package com.elsmasets.backend.service;

import com.elsmasets.backend.entity.Cliente;
import com.elsmasets.backend.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.elsmasets.backend.dto.CompraClienteDTO;
import com.elsmasets.backend.repository.DetalleVentaRepository;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    private final DetalleVentaRepository detalleVentaRepository;

    public List<Cliente> obtenerTodos() {
        return clienteRepository.findAll();
    }

    public List<Cliente> obtenerActivos() {
        return clienteRepository.findByActivoTrue();
    }

    public Optional<Cliente> obtenerPorId(Integer id) {
        return clienteRepository.findById(id);
    }

    public List<Cliente> buscarPorNombre(String nombre) {
        return clienteRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Cliente> obtenerPorTipo(Integer tipoClienteId) {
        return clienteRepository.findByTipoClienteId(tipoClienteId);
    }

    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public void eliminar(Integer id) {
        clienteRepository.deleteById(id);
    }

    public List<CompraClienteDTO> obtenerComprasPorCliente(Integer clienteId) {
        return detalleVentaRepository.findComprasPorCliente(clienteId);
    }
}