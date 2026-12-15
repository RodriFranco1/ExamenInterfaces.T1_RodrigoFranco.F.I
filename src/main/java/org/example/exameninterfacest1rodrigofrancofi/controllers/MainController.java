package org.example.exameninterfacest1rodrigofrancofi.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.example.exameninterfacest1rodrigofrancofi.HelloApplication;
import org.example.exameninterfacest1rodrigofrancofi.models.Mascota;

// Ventana principal
public class MainController {

    @FXML
    private ImageView imgLogo;
    @FXML
    private Label lblAlumno;
    @FXML
    private Label lblResumenEspecies;
    @FXML
    private Label lblTotalFacturado;
    @FXML
    private TextField txtBuscarNombre;
    @FXML
    private ComboBox<String> cmbFiltroEspecie;
    @FXML
    private TableView<Mascota> tablaMascotas;
    @FXML
    private TableColumn<Mascota, String> colNombre;
    @FXML
    private TableColumn<Mascota, String> colEspecie;
    @FXML
    private TableColumn<Mascota, String> colDueno;
    @FXML
    private Button btnNuevaMascota;
    @FXML
    private Button btnVerFicha;
    @FXML
    private Button btnEliminar;


}
