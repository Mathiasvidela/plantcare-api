package com.plantcare.api.repository;

import com.plantcare.api.entity.Planta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlantaRepository extends JpaRepository<Planta, Long> {
    List<Planta> findByIsDeletedFalse();
}
