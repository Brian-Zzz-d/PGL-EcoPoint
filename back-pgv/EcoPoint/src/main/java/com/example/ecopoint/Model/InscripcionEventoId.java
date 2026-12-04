package com.example.ecopoint.Model;

import java.io.Serializable;
import java.util.Objects;

public class InscripcionEventoId implements Serializable {

    private Integer usuario;
    private Integer evento;

    public InscripcionEventoId() {
    }

    public InscripcionEventoId(Integer usuario, Integer evento) {
        this.usuario = usuario;
        this.evento = evento;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InscripcionEventoId that = (InscripcionEventoId) o;
        return Objects.equals(usuario, that.usuario) && Objects.equals(evento, that.evento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(usuario, evento);
    }
}