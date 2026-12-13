package com.plantcare.api.config;

import com.plantcare.api.entity.TipoPlanta;
import com.plantcare.api.repository.TipoPlantaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner cargarTiposPlanta(TipoPlantaRepository repository){

        return args -> {
            List<String> tipos = List.of(
                    "Interior",
                    "Exterior",
                    "Suculenta",
                    "Cactus"
            );

            for (String nombre : tipos){

                if (!repository.existsByNombre(nombre)){
                    repository.save(new TipoPlanta(nombre));
                }

            }
        };
    }
}