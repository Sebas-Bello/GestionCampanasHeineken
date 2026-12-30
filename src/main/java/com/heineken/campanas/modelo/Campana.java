package com.heineken.campanas.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Campana {

    private int idCampana;
    private String nombre;
    private String marca;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private BigDecimal presupuesto;
    private String estado;

    public Campana(
            int idCampana,
            String nombre,
            String marca,
            LocalDate fechaInicio,
            LocalDate fechaFin,
            BigDecimal presupuesto,
            String estado) {

        this.idCampana = idCampana;
        this.nombre = nombre;
        this.marca = marca;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.presupuesto = presupuesto;
        this.estado = estado;
    }

    public int getIdCampana() {
        return idCampana;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMarca() {
        return marca;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public BigDecimal getPresupuesto() {
        return presupuesto;
    }

    public String getEstado() {
        return estado;
    }
}