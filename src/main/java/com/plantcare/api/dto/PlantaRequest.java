package com.plantcare.api.dto;

public record PlantaRequest (

    String nombre,
    Integer edad,
    Long tipoPlantaId
){
}
