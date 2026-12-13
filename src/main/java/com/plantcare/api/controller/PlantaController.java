package com.plantcare.api.controller;

import com.plantcare.api.dto.PlantaRequest;
import com.plantcare.api.entity.Planta;
import com.plantcare.api.service.PlantaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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


}
