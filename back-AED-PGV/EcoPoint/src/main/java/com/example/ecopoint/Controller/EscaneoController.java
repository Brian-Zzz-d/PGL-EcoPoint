package com.example.ecopoint.Controller;

import com.example.ecopoint.Model.Escaneo;
import com.example.ecopoint.Model.Residuo;
import com.example.ecopoint.Model.Usuario;
import com.example.ecopoint.Repository.EscaneoRepository;
import com.example.ecopoint.Repository.ResiduoRepository;
import com.example.ecopoint.Repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/escaneos")
@CrossOrigin(origins = "http://localhost:5173")
public class EscaneoController {

    private final EscaneoRepository escaneoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ResiduoRepository residuoRepository;

    public EscaneoController(EscaneoRepository escaneoRepository,
                             UsuarioRepository usuarioRepository,
                             ResiduoRepository residuoRepository) {
        this.escaneoRepository = escaneoRepository;
        this.usuarioRepository = usuarioRepository;
        this.residuoRepository = residuoRepository;
    }

    @GetMapping
    public List<Escaneo> listar() {
        return escaneoRepository.findAll();
    }

    @GetMapping("/usuario/{idUsuario}")
    public List<Escaneo> listarPorUsuario(@PathVariable Integer idUsuario) {
        return escaneoRepository.findByUsuario_IdUsuario(idUsuario);
    }

    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Map<String, Object> payload) {
        try {
            int idUsuario = Integer.parseInt(payload.get("idUsuario").toString());
            Integer idResiduo = Integer.parseInt(payload.get("idResiduo").toString());
            int cantidad = payload.containsKey("cantidad")
                    ? Integer.parseInt(payload.get("cantidad").toString())
                    : 1;

            Optional<Usuario> usuario = usuarioRepository.findById(idUsuario);
            Optional<Residuo> residuo = residuoRepository.findById(idResiduo);

            if (usuario.isEmpty() || residuo.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Usuario o Residuo no encontrado."));
            }

            Escaneo nuevo = new Escaneo(LocalDateTime.now(), cantidad, usuario.get(), residuo.get());
            Escaneo guardado = escaneoRepository.save(nuevo);
            return new ResponseEntity<>(guardado, HttpStatus.CREATED);

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Datos inválidos para registrar el escaneo."));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (escaneoRepository.existsById(id)) {
            escaneoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}