package com.elsmasets.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "notificaciones")
public class Notificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(nullable = false, length = 50)
    private String titulo;

    @Column(nullable = false, length = 255)
    private String mensaje;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "tipo_id", nullable = false)
    private TipoNotificacion tipo;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "prioridad_id", nullable = false)
    private Prioridad prioridad;

    @Column(nullable = false)
    private Boolean leida = false;

    @Column(updatable = false)
    private LocalDateTime fechaCreacion;

    private LocalDateTime fechaLectura;
}