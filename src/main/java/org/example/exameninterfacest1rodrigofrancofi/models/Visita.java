package org.example.exameninterfacest1rodrigofrancofi.models;

import java.time.LocalDate;

/** Consulta, revisión o tratamiento realizado a una mascota. */
public class Visita {

    private Integer id;
    private final LocalDate fecha;
    private final String motivo;
    private final double importe;

    public Visita(LocalDate fecha, String motivo, double importe) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public LocalDate getFecha() { return fecha; }
    public String getMotivo() { return motivo; }
    public double getImporte() { return importe; }
}
