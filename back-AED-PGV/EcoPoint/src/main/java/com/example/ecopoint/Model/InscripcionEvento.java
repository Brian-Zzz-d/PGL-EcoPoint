package com.example.ecopoint.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "INSCRIPCION_EVENTO")
@IdClass(InscripcionEventoId.class)
public class InscripcionEvento {

    @Id
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Id
    @ManyToOne
    @JoinColumn(name = "id_evento", nullable = false)
    private Evento evento;

    @Column(name = "fecha_inscripcion", nullable = false)
    private LocalDateTime fechaInscripcion;

    public InscripcionEvento() {
        this.fechaInscripcion = LocalDateTime.now();
    }

    public InscripcionEvento(Usuario usuario, Evento evento, LocalDateTime fechaInscripcion) {
        this.usuario = usuario;
        this.evento = evento;
        this.fechaInscripcion = fechaInscripcion != null ? fechaInscripcion : LocalDateTime.now();
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Evento getEvento() {
        return evento;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public LocalDateTime getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDateTime fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }
}