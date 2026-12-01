package com.plantcare.api.entity;


import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "riegos")
public class Riego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fechaRiego;

    @ManyToOne
    @JoinColumn(name = "planta_id", nullable = false)
    private Planta planta;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;



    public Riego() {
    }

    public Riego(LocalDate fechaRiego, Planta planta, Usuario usuario) {
        this.fechaRiego = LocalDate.now();
        this.planta = planta;
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getFechaRiego() {
        return fechaRiego;
    }

    public void setFechaRiego(LocalDate fechaRiego) {
        this.fechaRiego = fechaRiego;
    }

    public Planta getPlanta() {
        return planta;
    }

    public void setPlanta(Planta planta) {
        this.planta = planta;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
