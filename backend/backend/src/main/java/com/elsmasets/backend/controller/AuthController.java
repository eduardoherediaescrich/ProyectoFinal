package com.elsmasets.backend.controller;

import com.elsmasets.backend.config.JwtUtil;
import com.elsmasets.backend.dto.LoginRequestDTO;
import com.elsmasets.backend.dto.LoginResponseDTO;
import com.elsmasets.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    /// Endpoint de login — devuelve un token JWT si las credenciales son correctas
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
        return usuarioRepository.findByEmail(request.getEmail())
                .filter(usuario -> passwordEncoder.matches(
                        request.getContrasenya(),
                        usuario.getContrasenya()))
                .map(usuario -> {
                    String token = jwtUtil.generarToken(usuario.getEmail());
                    return ResponseEntity.ok(new LoginResponseDTO(
                            token,
                            usuario.getId(),
                            usuario.getNombre() + " " + usuario.getApellido1(),
                            usuario.getEmail(),
                            usuario.getRol().getNombre()
                    ));
                })
                .orElse(ResponseEntity.status(401).build());
    }
}