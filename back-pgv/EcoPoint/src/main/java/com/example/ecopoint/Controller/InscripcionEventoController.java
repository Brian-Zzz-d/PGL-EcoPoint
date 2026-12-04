package com.example.ecopoint.Controller;

import com.example.ecopoint.Model.Evento;
import com.example.ecopoint.Model.InscripcionEvento;
import com.example.ecopoint.Model.InscripcionEventoId;
import com.example.ecopoint.Model.Usuario;
import com.example.ecopoint.Repository.EventoRepository;
import com.example.ecopoint.Repository.InscripcionEventoRepository;
import com.example.ecopoint.Repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/inscripciones")
@CrossOrigin(origins = "http://localhost:5173")
public class InscripcionEventoController {

    private final InscripcionEventoRepository inscripcionRepository;
    private final UsuarioRepository usuarioRepository;
    private final EventoRepository eventoRepository;

    public InscripcionEventoController(InscripcionEventoRepository inscripcionRepository,
                                       UsuarioRepository usuarioRepository,
                                       EventoRepository eventoRepository) {
        this.inscripcionRepository = inscripcionRepository;
        this.usuarioRepository = usuarioRepository;
        this.eventoRepository = eventoRepository;
    }

    @GetMapping
    public List<InscripcionEvento> listar() {
        return inscripcionRepository.findAll();
    }

    @GetMapping("/usuario/{idUsuario}")
    public List<InscripcionEvento> listarPorUsuario(@PathVariable Integer idUsuario) {
        return inscripcionRepository.findByUsuario_IdUsuario(idUsuario);
    }

    @GetMapping("/evento/{idEvento}")
    public List<InscripcionEvento> listarPorEvento(@PathVariable Integer idEvento) {
        return inscripcionRepository.findByEvento_Id(idEvento);
    }

    @PostMapping
    public ResponseEntity<?> inscribir(@RequestBody Map<String, Object> payload) {
        try {
            int idUsuario = Integer.parseInt(payload.get("idUsuario").toString());
            int idEvento = Integer.parseInt(payload.get("idEvento").toString());

            InscripcionEventoId idCompuesto = new InscripcionEventoId(idUsuario, idEvento);
            if (inscripcionRepository.existsById(idCompuesto)) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(Map.of("message", "El usuario ya está inscrito en este evento."));
            }

            Optional<Usuario> usuario = usuarioRepository.findById(idUsuario);
            Optional<Evento> evento = eventoRepository.findById(idEvento);

            if (usuario.isEmpty() || evento.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Usuario o Evento no encontrado."));
            }

            InscripcionEvento nueva = new InscripcionEvento(usuario.get(), evento.get(), LocalDateTime.now());
            InscripcionEvento guardada = inscripcionRepository.save(nueva);
            return new ResponseEntity<>(guardada, HttpStatus.CREATED);

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Datos inválidos para realizar la inscripción."));
        }
    }

    @DeleteMapping("/{idUsuario}/{idEvento}")
    public ResponseEntity<Void> cancelar(@PathVariable Integer idUsuario, @PathVariable Integer idEvento) {
        InscripcionEventoId idCompuesto = new InscripcionEventoId(idUsuario, idEvento);
        if (inscripcionRepository.existsById(idCompuesto)) {
            inscripcionRepository.deleteById(idCompuesto);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}