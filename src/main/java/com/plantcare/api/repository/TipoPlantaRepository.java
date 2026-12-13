package com.plantcare.api.repository;

import com.plantcare.api.entity.TipoPlanta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoPlantaRepository extends JpaRepository<TipoPlanta, Long> {

    boolean existsByNombre(String nombre);

}
