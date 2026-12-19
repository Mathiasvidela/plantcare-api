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

    public Planta actualizarPlanta(Long id, PlantaRequest request) {

        Planta planta = plantaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "La planta no existe"
                ));

        if (Boolean.TRUE.equals(planta.getIsDeleted())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La planta está eliminada y no se puede actualizar"
            );
        }

        TipoPlanta tipo = tipoPlantaRepository
                .findById(request.tipoPlantaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "El tipo de planta no existe"
                ));

        planta.setNombre(request.nombre());
        planta.setEdad(request.edad());
        planta.setTipoPlanta(tipo);

        return plantaRepository.save(planta);
    }


    public void eliminarPlanta(Long id) {

        Planta planta = plantaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "La planta no existe"
                ));

        if (Boolean.TRUE.equals(planta.getIsDeleted())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La planta ya está eliminada"
            );
        }

        planta.setIsDeleted(true);
        plantaRepository.save(planta);
    }









}
