package app.web.controller;

import app.web.service.SolicitudService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/solicitudes")
public class SolicitudController {

    private final SolicitudService solicitudService;

    @GetMapping
    public String vista(Model model) {
        model.addAttribute("solicitudes", solicitudService.listarSolicitudes());
        return "solicitudes";
    }

    @GetMapping("/eliminadas")
    public String vistaEliminadas(Model model) {
        model.addAttribute("eliminadas", solicitudService.listarEliminadas());
        return "eliminadas";
    }

    @PostMapping("/crear")
    public String crear(@RequestParam String codigo, @RequestParam String detalle, Authentication auth) {
        String username = auth.getName();
        Long usuarioId = solicitudService.obtenerIdUsuario(username);
        solicitudService.registrarSolicitud(codigo, detalle, usuarioId);
        return "redirect:/solicitudes";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Long id, @RequestParam String motivo, Authentication auth) {
        String username = auth.getName();
        Long usuarioId = solicitudService.obtenerIdUsuario(username);
        solicitudService.eliminarSolicitud(id, motivo, usuarioId);
        return "redirect:/solicitudes";
    }
}
