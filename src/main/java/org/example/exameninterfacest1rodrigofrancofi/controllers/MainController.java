package org.example.exameninterfacest1rodrigofrancofi.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.example.exameninterfacest1rodrigofrancofi.HelloApplication;
import org.example.exameninterfacest1rodrigofrancofi.data.ClinicaRepository;
import org.example.exameninterfacest1rodrigofrancofi.models.Mascota;

// Ventana principal
public class MainController {

    @FXML private ImageView imgLogo;
    @FXML private Label lblAlumno;
    @FXML private Label lblResumenEspecies;
    @FXML private Label lblTotalFacturado;
    @FXML private TextField txtBuscarNombre;
    @FXML private ComboBox<String> cmbFiltroEspecie;
    @FXML private TableView<Mascota> tablaMascotas;
    @FXML private TableColumn<Mascota, String> colNombre;
    @FXML private TableColumn<Mascota, String> colEspecie;
    @FXML private TableColumn<Mascota, String> colDueno;
    @FXML private Button btnNuevaMascota;
    @FXML private Button btnVerFicha;
    @FXML private Button btnEliminar;

    private final ClinicaRepository repo = ClinicaRepository.getInstancia();

    // ejecuta tras cargar
    @FXML
    private void initialize() {
        imgLogo.setImage(new Image(getClass().getResourceAsStream("/logo_app_mascotas_veterinaria.png")));
        lblAlumno.setText(HelloApplication.ALUMNO);

        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colDueno.setCellValueFactory(new PropertyValueFactory<>("nombreDueno"));
        tablaMascotas.setItems(repo.getMascotas());
    }

    // H5
    @FXML
    private void onNuevaMascota() {
    }

    // H6
    @FXML
    private void onVerFicha() {
    }

    // H7
    @FXML
    private void onEliminarMascota() {
    }
}
