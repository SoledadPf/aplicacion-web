package app.web.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "Solicitudes")
public class Solicitud {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigo;
    private String detalle;
    @Column(name = "fechaRegistro")
    private LocalDateTime fechaRegistro = LocalDateTime.now();
    private boolean modificada;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
}
