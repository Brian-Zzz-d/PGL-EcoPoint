package com.example.ecopoint.Controller;

import com.example.ecopoint.Model.Evento;
import com.example.ecopoint.Model.PuntoLimpio;
import com.example.ecopoint.Model.Usuario;
import com.example.ecopoint.Repository.EventoRepository;
import com.example.ecopoint.Repository.PuntoLimpioRepository;
import com.example.ecopoint.Repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/eventos")
@CrossOrigin(origins = "http://localhost:5173")
public class EventoController {

    private final EventoRepository eventoRepository;
    private final UsuarioRepository usuarioRepository;
    private final PuntoLimpioRepository puntoLimpioRepository;

    public EventoController(EventoRepository eventoRepository,
                            UsuarioRepository usuarioRepository,
                            PuntoLimpioRepository puntoLimpioRepository) {
        this.eventoRepository = eventoRepository;
        this.usuarioRepository = usuarioRepository;
        this.puntoLimpioRepository = puntoLimpioRepository;
    }

    @GetMapping
    public List<Evento> listar() {
        return eventoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Evento> obtenerPorId(@PathVariable Integer id) {
        return eventoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Map<String, Object> payload) {
        try {
            String titulo = payload.get("titulo").toString();
            LocalDate fecha = LocalDate.parse(payload.get("fecha").toString());
            LocalTime hora = LocalTime.parse(payload.get("hora").toString());
            String puntoEncuentro = payload.get("puntoEncuentro").toString();
            int idOrganizador = Integer.parseInt(payload.get("idOrganizador").toString());

            Optional<Usuario> organizador = usuarioRepository.findById(idOrganizador);
            if (organizador.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Organizador no encontrado."));
            }

            PuntoLimpio puntoLimpio = null;
            if (payload.get("idPunto") != null && !payload.get("idPunto").toString().isEmpty()) {
                Integer idPunto = Integer.parseInt(payload.get("idPunto").toString());
                puntoLimpio = puntoLimpioRepository.findById(idPunto).orElse(null);
            }

            Evento nuevo = new Evento(titulo, fecha, hora, puntoEncuentro, organizador.get(), puntoLimpio);
            Evento guardado = eventoRepository.save(nuevo);
            return new ResponseEntity<>(guardado, HttpStatus.CREATED);

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Datos inválidos para crear el evento."));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (eventoRepository.existsById(id)) {
            eventoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}