package com.example.ecopoint.Repository;

import com.example.ecopoint.Model.Escaneo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EscaneoRepository extends JpaRepository<Escaneo, Integer> {
    List<Escaneo> findByUsuario_IdUsuario(Integer idUsuario);
    List<Escaneo> findByResiduo_IdResiduo(Integer idResiduo);
}