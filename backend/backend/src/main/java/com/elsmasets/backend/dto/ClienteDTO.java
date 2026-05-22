package com.elsmasets.backend.dto;

import com.elsmasets.backend.entity.Cliente;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ClienteDTO {

    private Integer id;
    private String nombre;
    private String cifNif;
    private String email;
    private String telefono;
    private String calle;
    private String numero;
    private String puerta;
    private String codigoPostal;
    private String municipioNombre;
    private String tipoClienteNombre;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    /// Convierte una entidad Cliente a ClienteDTO
    public static ClienteDTO fromEntity(Cliente cliente) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setCifNif(cliente.getCifNif());
        dto.setEmail(cliente.getEmail());
        dto.setTelefono(cliente.getTelefono());
        dto.setCalle(cliente.getCalle());
        dto.setNumero(cliente.getNumero());
        dto.setPuerta(cliente.getPuerta());
        dto.setCodigoPostal(cliente.getCodigoPostal());
        dto.setMunicipioNombre(cliente.getMunicipio().getNombre());
        dto.setTipoClienteNombre(cliente.getTipoCliente().getNombre());
        dto.setActivo(cliente.getActivo());
        dto.setFechaCreacion(cliente.getFechaCreacion());
        dto.setFechaActualizacion(cliente.getFechaActualizacion());
        return dto;
    }
}