package com.plantcare.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tipos_planta" )
public class TipoPlanta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;



    public TipoPlanta() {
    }

    public TipoPlanta( String nombre) {
        this.nombre = nombre;
    }



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

}