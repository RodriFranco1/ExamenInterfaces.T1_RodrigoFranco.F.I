package org.example.exameninterfacest1rodrigofrancofi.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.example.exameninterfacest1rodrigofrancofi.HelloApplication;
import org.example.exameninterfacest1rodrigofrancofi.models.Mascota;
import org.example.exameninterfacest1rodrigofrancofi.models.Visita;

import java.time.format.DateTimeFormatter;

// Ventana de ficha de mascota
public class FichaMascotaController {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @FXML private ImageView imgLogo;
    @FXML private Label lblAlumno;
    @FXML private Label lblTitulo;
    @FXML private Label lblDatos;
    @FXML private TableView<Visita> tablaVisitas;
    @FXML private TableColumn<Visita, String> colFecha;
    @FXML private TableColumn<Visita, String> colMotivo;
    @FXML private TableColumn<Visita, String> colImporte;

    private Mascota mascota;

    // ejecuta tras cargar
    @FXML
    private void initialize() {
        imgLogo.setImage(new Image(getClass().getResourceAsStream("/logo_app_mascotas_veterinaria.png")));
        lblAlumno.setText(HelloApplication.ALUMNO);

        colFecha.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFecha().format(FORMATO)));
        colMotivo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMotivo()));
        colImporte.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.2f €", c.getValue().getImporte())));
    }

    // se llama después de cargar la vista, con la mascota elegida
    public void cargar(Mascota mascota) {
        this.mascota = mascota;
        lblTitulo.setText("Ficha de " + mascota.getNombre());
        tablaVisitas.setItems(mascota.getVisitas());
        mostrarDatos();
    }

    // H6: datos, última visita y total facturado
    private void mostrarDatos() {
        String nacimiento = mascota.getFechaNacimiento() == null
                ? "sin fecha" : mascota.getFechaNacimiento().format(FORMATO);
        String ultima = mascota.getUltimaVisita() == null
                ? "sin visitas" : mascota.getUltimaVisita().format(FORMATO);

        lblDatos.setText("Especie: " + mascota.getEspecie()
                + "\nFecha de nacimiento: " + nacimiento
                + "\nDueño: " + mascota.getNombreDueno()
                + "\nTeléfono: " + mascota.getTelefonoDueno()
                + "\nÚltima visita: " + ultima
                + "\nTotal facturado: " + String.format("%.2f €", mascota.getTotalFacturado()));
    }

    @FXML
    private void onCerrarClick() {
        ((Stage) lblTitulo.getScene().getWindow()).close();
    }
}