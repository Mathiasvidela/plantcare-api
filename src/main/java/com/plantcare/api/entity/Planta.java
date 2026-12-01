package com.plantcare.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "plantas")
public class Planta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private Integer edad;

    @Column(nullable = false)
    private Boolean isDeleted = false;

    @ManyToOne
    @JoinColumn(name = "tipo_planta_id", nullable = false)
    private TipoPlanta tipoPlanta;



    public Planta() {
    }

    public Planta(String nombre, Integer edad, Boolean isDeleted, TipoPlanta tipoPlanta) {
        this.nombre = nombre;
        this.edad = edad;
        this.isDeleted = isDeleted;
        this.tipoPlanta = tipoPlanta;
    }



    public Long getId() {
        return id;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsdeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public TipoPlanta getTipoPlanta() {
        return tipoPlanta;
    }

    public void setTipoPlanta(TipoPlanta tipoPlanta) {
        this.tipoPlanta = tipoPlanta;
    }

}
