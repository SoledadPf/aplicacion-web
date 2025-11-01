package app.web.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "SolicitudesEliminadas")
public class SolicitudEliminada {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigo;
    private String detalle;
    private String motivo;
    @Column(name = "fechaEliminacion")
    private LocalDateTime fechaEliminacion = LocalDateTime.now();

    @ManyToOne
        @JoinColumn(name = "usuarioElimina_id")
        private Usuario usuarioElimina;
}
