package com.elsmasets.backend.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class LoginResponseDTO {

    private String token;
    private Integer usuarioId;
    private String nombre;
    private String email;
    private String rolNombre;

    public LoginResponseDTO(String token, Integer usuarioId, String nombre, String email, String rolNombre) {
        this.token = token;
        this.usuarioId = usuarioId;
        this.nombre = nombre;
        this.email = email;
        this.rolNombre = rolNombre;
    }
}