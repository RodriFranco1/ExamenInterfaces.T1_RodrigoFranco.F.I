package org.example.exameninterfacest1rodrigofrancofi.controllers;

import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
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
    private FilteredList<Mascota> listaFiltrada;

    // ejecuta tras cargar
    @FXML
    private void initialize() {
        imgLogo.setImage(new Image(getClass().getResourceAsStream("/logo_app_mascotas_veterinaria.png")));
        lblAlumno.setText(HelloApplication.ALUMNO);

        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colDueno.setCellValueFactory(new PropertyValueFactory<>("nombreDueno"));

        // lista filtrada: muestra los datos sin cambiar la lista original
        listaFiltrada = new FilteredList<>(repo.getMascotas(), m -> true);
        tablaMascotas.setItems(listaFiltrada);

        cmbFiltroEspecie.getItems().add("Todas");
        cmbFiltroEspecie.getItems().addAll(ClinicaRepository.ESPECIES);
        cmbFiltroEspecie.setValue("Todas");

        // H2: cada cambio vuelve a filtrar
        txtBuscarNombre.textProperty().addListener((obs, anterior, nuevo) -> aplicarFiltro());
        cmbFiltroEspecie.valueProperty().addListener((obs, anterior, nuevo) -> aplicarFiltro());

        // H3: el botón Eliminar solo está activo si hay una mascota seleccionada
        btnEliminar.disableProperty().bind(tablaMascotas.getSelectionModel().selectedItemProperty().isNull());

        // H6: lo mismo para Ver ficha
        btnVerFicha.disableProperty().bind(tablaMascotas.getSelectionModel().selectedItemProperty().isNull());

        // H4: resumen al abrir la ventana
        actualizarResumen();
    }

    // H2: filtra por nombre (sin mayúsculas) y por especie
    private void aplicarFiltro() {
        String texto = txtBuscarNombre.getText().trim().toLowerCase();
        String especie = cmbFiltroEspecie.getValue();

        listaFiltrada.setPredicate(m -> m.getNombre().toLowerCase().contains(texto)
                && ("Todas".equals(especie) || m.getEspecie().equals(especie)));
    }

    // H4: número de mascotas por especie y total facturado
    private void actualizarResumen() {
        StringBuilder especies = new StringBuilder();
        for (String especie : ClinicaRepository.ESPECIES) {
            especies.append(especie).append(": ").append(repo.contarEspecie(especie)).append("   ");
        }
        lblResumenEspecies.setText(especies.toString().trim());
        lblTotalFacturado.setText(String.format("Total facturado: %.2f €", repo.getTotalFacturadoClinica()));
    }

    // H5: abre el alta y, al cerrarla, actualiza el resumen
    @FXML
    private void onNuevaMascota() {
        HelloApplication.mostrarModal(HelloApplication.cargarVista("alta-mascota-view.fxml"), "Alta de mascota");
        actualizarResumen();
    }

    // H6: abre la ficha de la mascota seleccionada y, al cerrarla, actualiza el resumen
    @FXML
    private void onVerFicha() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            return;
        }

        FXMLLoader cargador = HelloApplication.cargarVista("ficha-mascota-view.fxml");
        FichaMascotaController ficha = cargador.getController();
        ficha.cargar(seleccionada); // se pasa la mascota después de cargar la vista

        HelloApplication.mostrarModal(cargador, "Ficha de " + seleccionada.getNombre());
        actualizarResumen(); // la ficha puede haber cambiado datos
    }

    // H3: pide confirmación y borra la mascota seleccionada
    @FXML
    private void onEliminarMascota() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
                "Se borrarán la mascota y todo su historial de visitas.", ButtonType.OK, ButtonType.CANCEL);
        confirmacion.setTitle("Baja de mascota");
        confirmacion.setHeaderText("¿Dar de baja a " + seleccionada.getNombre() + "?");

        // solo se borra si el usuario pulsa OK
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            repo.eliminarMascota(seleccionada);
            actualizarResumen(); // H4
        }
    }
}