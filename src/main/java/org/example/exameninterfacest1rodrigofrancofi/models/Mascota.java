package org.example.exameninterfacest1rodrigofrancofi.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

// Modelo de datos de una mascota
public class Mascota {

    private Integer id;
    private final String nombre;
    private final String especie;
    private final LocalDate fechaNacimiento;
    private final String nombreDueno;
    private final String telefonoDueno;
    private LocalDate ultimaVisita;
    private final ObservableList<Visita> visitas = FXCollections.observableArrayList();

    public Mascota(String nombre, String especie, LocalDate fechaNacimiento,
                   String nombreDueno, String telefonoDueno) {
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.nombreDueno = nombreDueno;
        this.telefonoDueno = telefonoDueno;
    }

    // visitas
    public void addVisita(Visita visita) {
        visitas.add(visita);
        if (ultimaVisita == null || visita.getFecha().isAfter(ultimaVisita)) {
            ultimaVisita = visita.getFecha();
        }
    }

    // importe total facturado por todas las visitas de la mascota
    public double getTotalFacturado() {
        double total = 0;
        for (Visita v : visitas) {
            total += v.getImporte();
        }
        return total;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getNombreDueno() { return nombreDueno; }
    public String getTelefonoDueno() { return telefonoDueno; }
    public LocalDate getUltimaVisita() { return ultimaVisita; }
    public ObservableList<Visita> getVisitas() { return visitas; }
}