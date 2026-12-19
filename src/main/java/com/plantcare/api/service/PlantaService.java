package com.plantcare.api.service;

import com.plantcare.api.dto.PlantaRequest;
import com.plantcare.api.entity.Planta;
import com.plantcare.api.entity.TipoPlanta;
import com.plantcare.api.repository.PlantaRepository;
import com.plantcare.api.repository.TipoPlantaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PlantaService {

    private final PlantaRepository plantaRepository;
    private final TipoPlantaRepository tipoPlantaRepository;

    public PlantaService(PlantaRepository plantaRepository, TipoPlantaRepository tipoPlantaRepository){
        this.plantaRepository = plantaRepository;
        this.tipoPlantaRepository = tipoPlantaRepository;
    }

    public Planta registrarPlanta(PlantaRequest request){

        TipoPlanta tipo = tipoPlantaRepository
                .findById(request.tipoPlantaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "El tipo de planta no existe"
                ));

        Planta planta = new Planta(
                request.nombre(),
                request.edad(),
                tipo
        );

        return  plantaRepository.save(planta);

    }

    public List<Planta> obtenerPlantasActivas(){
        return plantaRepository.findByIsDeletedFalse();
    }
}
