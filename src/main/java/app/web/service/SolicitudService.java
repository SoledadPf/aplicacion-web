package app.web.service;

import app.web.repository.UsuarioRepository;
import app.web.repository.SolicitudRepository;
import app.web.repository.SolicitudEliminadaRepository;
import app.web.model.Solicitud;
import app.web.model.SolicitudEliminada;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SolicitudService {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private SolicitudRepository solicitudRepository;
    @Autowired
    private SolicitudEliminadaRepository solicitudEliminadaRepository;

    public Long obtenerIdUsuario(String username) {
        return usuarioRepository.findByUsername(username)
                .map(u -> u.getId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public void registrarSolicitud(String codigo, String detalle, Long usuarioId) {
        jdbcTemplate.update("EXEC sp_registrar_solicitud ?, ?, ?", codigo, detalle, usuarioId);
    }

    public void eliminarSolicitud(Long id, String motivo, Long usuarioId) {
        jdbcTemplate.update("EXEC sp_eliminar_solicitud ?, ?, ?", id, motivo, usuarioId);
    }

    public java.util.List<Solicitud> listarSolicitudes() {
        return solicitudRepository.findAll();
    }

    public java.util.List<SolicitudEliminada> listarEliminadas() {
        return solicitudEliminadaRepository.findAll();
    }
}
