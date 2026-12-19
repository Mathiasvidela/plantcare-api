package com.plantcare.api.controller;

import com.plantcare.api.dto.PlantaRequest;
import com.plantcare.api.entity.Planta;
import com.plantcare.api.service.PlantaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plantas")
public class PlantaController {

    private final PlantaService plantaService;

    public PlantaController(PlantaService plantaService) {
        this.plantaService = plantaService;
    }


    @PostMapping
    public ResponseEntity<Planta> registrarPlanta(@RequestBody PlantaRequest request) {

        Planta planta = plantaService.registrarPlanta(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(planta);

    }

    @GetMapping
    public ResponseEntity<List<Planta>> obtenerPlantasActivas() {
        List<Planta> plantas = plantaService.obtenerPlantasActivas();
        return ResponseEntity.ok(plantas);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Planta> actualizarPlanta(
            @PathVariable Long id,
            @RequestBody PlantaRequest request)
    {
        Planta plantaActualizada = plantaService.actualizarPlanta(id, request);
        return ResponseEntity.ok(plantaActualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPlanta(@PathVariable Long id) {
        plantaService.eliminarPlanta(id);
        return ResponseEntity.noContent().build();
    }



}
