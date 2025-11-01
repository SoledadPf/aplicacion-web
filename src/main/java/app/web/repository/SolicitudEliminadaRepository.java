package app.web.repository;

import app.web.model.SolicitudEliminada;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitudEliminadaRepository extends JpaRepository<SolicitudEliminada, Long> {
}
