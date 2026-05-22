package com.elsmasets.backend.dto;

import com.elsmasets.backend.entity.Contacto;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ContactoDTO {

    private Integer id;
    private String nombre;
    private String cargo;
    private String email;
    private String telefono;
    private String tipoNombre;
    private String empresa;
    private String observaciones;
    private Boolean activo;
    private LocalDate fechaCreacion;

    /// Convierte una entidad Contacto a ContactoDTO
    public static ContactoDTO fromEntity(Contacto contacto) {
        ContactoDTO dto = new ContactoDTO();
        dto.setId(contacto.getId());
        dto.setNombre(contacto.getNombre());
        dto.setCargo(contacto.getCargo());
        dto.setEmail(contacto.getEmail());
        dto.setTelefono(contacto.getTelefono());
        dto.setTipoNombre(contacto.getTipo().getNombre());
        dto.setEmpresa(contacto.getEmpresa());
        dto.setObservaciones(contacto.getObservaciones());
        dto.setActivo(contacto.getActivo());
        dto.setFechaCreacion(contacto.getFechaCreacion());
        return dto;
    }
}