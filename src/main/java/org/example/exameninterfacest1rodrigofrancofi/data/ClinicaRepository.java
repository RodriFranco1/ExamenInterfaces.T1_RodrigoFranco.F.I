package org.example.exameninterfacest1rodrigofrancofi.data;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.exameninterfacest1rodrigofrancofi.models.Mascota;
import org.example.exameninterfacest1rodrigofrancofi.models.Visita;

import java.time.LocalDate;

// Repositorio en memoria: los datos se pierden al cerrar la aplicación
public class ClinicaRepository {

    public static final String[] ESPECIES = {"Perro", "Gato", "Conejo", "Ave"};

    private static ClinicaRepository instancia;

    private final ObservableList<Mascota> mascotas = FXCollections.observableArrayList();
    private int siguienteIdMascota = 1;
    private int siguienteIdVisita = 1;

    private ClinicaRepository() {
        cargarDatosEjemplo();
    }

    /** Única instancia: todas las ventanas comparten los mismos datos. */
    public static ClinicaRepository getInstancia() {
        if (instancia == null) {
            instancia = new ClinicaRepository();
        }
        return instancia;
    }

    public ObservableList<Mascota> getMascotas() {
        return mascotas;
    }

    public void addMascota(Mascota mascota) {
        mascota.setId(siguienteIdMascota++);
        mascotas.add(mascota);
    }

    public void eliminarMascota(Mascota mascota) {
        mascotas.remove(mascota);
    }

    public void registrarVisita(Mascota mascota, Visita visita) {
        visita.setId(siguienteIdVisita++);
        mascota.addVisita(visita);
    }

    private void cargarDatosEjemplo() {
        Mascota luna = new Mascota("Luna", "Perro", LocalDate.of(2019, 4, 12), "Ana García", "611223344");
        addMascota(luna);
        registrarVisita(luna, new Visita(LocalDate.of(2026, 3, 10), "Vacunación", 45.00));
        registrarVisita(luna, new Visita(LocalDate.of(2026, 9, 2), "Revisión", 30.00));

        Mascota max = new Mascota("Max", "Perro", LocalDate.of(2021, 7, 1), "Pedro López", "622334455");
        addMascota(max);
        registrarVisita(max, new Visita(LocalDate.of(2025, 11, 20), "Cirugía", 180.50));

        addMascota(new Mascota("Rocky", "Perro", LocalDate.of(2015, 1, 20), "Lucía Martín", "633445566"));

        Mascota michi = new Mascota("Michi", "Gato", LocalDate.of(2020, 11, 5), "Carmen Ruiz", "644556677");
        addMascota(michi);
        registrarVisita(michi, new Visita(LocalDate.of(2026, 5, 14), "Revisión", 25.00));

        addMascota(new Mascota("Nala", "Gato", LocalDate.of(2023, 2, 14), "Jorge Sanz", "655667788"));

        Mascota coco = new Mascota("Coco", "Conejo", LocalDate.of(2022, 6, 30), "Marta Gil", "666778899");
        addMascota(coco);
        registrarVisita(coco, new Visita(LocalDate.of(2026, 1, 8), "Vacunación", 15.75));

        addMascota(new Mascota("Copito", "Conejo", LocalDate.of(2024, 9, 9), "Elena Ortiz", "677889900"));
    }
    // H4: número de mascotas de una especie
    public int contarEspecie(String especie) {
        int total = 0;
        for (Mascota m : mascotas) {
            if (m.getEspecie().equals(especie)) {
                total++;
            }
        }
        return total;
    }

    // H4: suma de todas las visitas de la clínica
    public double getTotalFacturadoClinica() {
        double total = 0;
        for (Mascota m : mascotas) {
            total += m.getTotalFacturado();
        }
        return total;
    }
}
