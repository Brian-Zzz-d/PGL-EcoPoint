package com.example.ecopoint.Repository;

import com.example.ecopoint.Model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Integer> {
    List<Evento> findByOrganizador_IdUsuario(Integer idOrganizador);
}