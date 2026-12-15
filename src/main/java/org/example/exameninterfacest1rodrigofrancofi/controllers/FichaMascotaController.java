package org.example.exameninterfacest1rodrigofrancofi.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.example.exameninterfacest1rodrigofrancofi.HelloApplication;
import org.example.exameninterfacest1rodrigofrancofi.data.ClinicaRepository;
import org.example.exameninterfacest1rodrigofrancofi.models.Mascota;
import org.example.exameninterfacest1rodrigofrancofi.models.Visita;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Ventana de ficha de mascota (modal)
public class FichaMascotaController {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final ClinicaRepository repo = ClinicaRepository.getInstancia();

    @FXML private ImageView imgLogo;
    @FXML private Label lblAlumno;
    @FXML private Label lblTitulo;
    @FXML private Label lblDatos;
    @FXML private Label lblTotales;           // H8
    @FXML private TableView<Visita> tablaVisitas;
    @FXML private TableColumn<Visita, String> colFecha;
    @FXML private TableColumn<Visita, String> colMotivo;
    @FXML private TableColumn<Visita, String> colImporte;
    @FXML private DatePicker dpFechaVisita;
    @FXML private TextField txtMotivo;
    @FXML private TextField txtImporte;
    @FXML private Label lblError;

    private Mascota mascota;

    // ejecuta tras cargar
    @FXML
    private void initialize() {
        imgLogo.setImage(new Image(getClass().getResourceAsStream("/logo_app_mascotas_veterinaria.png")));
        lblAlumno.setText(HelloApplication.ALUMNO);

        colFecha.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFecha().format(FORMATO)));
        colMotivo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMotivo()));
        colImporte.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.2f €", c.getValue().getImporte())));

        dpFechaVisita.setValue(LocalDate.now()); // H7: la fecha por defecto es hoy
    }

    // se llama después de cargar la vista, con la mascota elegida
    public void cargar(Mascota mascota) {
        this.mascota = mascota;
        lblTitulo.setText("Ficha de " + mascota.getNombre());
        tablaVisitas.setItems(mascota.getVisitas());
        mostrarDatos();
        mostrarTotales();
    }

    // H6: datos y última visita
    private void mostrarDatos() {
        String nacimiento = mascota.getFechaNacimiento() == null
                ? "sin fecha" : mascota.getFechaNacimiento().format(FORMATO);
        String ultima = mascota.getUltimaVisita() == null
                ? "sin visitas" : mascota.getUltimaVisita().format(FORMATO);

        lblDatos.setText("Especie: " + mascota.getEspecie()
                + "\nFecha de nacimiento: " + nacimiento
                + "\nDueño: " + mascota.getNombreDueno()
                + "\nTeléfono: " + mascota.getTelefonoDueno()
                + "\nÚltima visita: " + ultima);
    }

    // H8: número de visitas y coste total, siempre al día
    private void mostrarTotales() {
        lblTotales.setText("Visitas: " + mascota.getVisitas().size()
                + "   ·   Coste total: " + String.format("%.2f €", mascota.getTotalFacturado()));
    }

    // H7: valida el formulario y registra la visita
    @FXML
    private void onRegistrarVisitaClick() {
        String errores = validar();
        if (!errores.isEmpty()) {
            lblError.setText(errores);
            return;
        }

        repo.registrarVisita(mascota, new Visita(dpFechaVisita.getValue(), txtMotivo.getText().trim(), leerImporte()));
        limpiarFormulario();
        mostrarDatos();
        mostrarTotales(); // H8: el número de visitas y el coste cambian
    }

    @FXML
    private void onCerrarClick() {
        ((Stage) lblTitulo.getScene().getWindow()).close();
    }

    // H7: revisa los tres campos obligatorios y devuelve los errores
    private String validar() {
        boolean fechaMal = dpFechaVisita.getValue() == null;
        boolean motivoMal = txtMotivo.getText().isBlank();
        boolean importeMal = leerImporte() < 0;

        marcar(dpFechaVisita, fechaMal);
        marcar(txtMotivo, motivoMal);
        marcar(txtImporte, importeMal);

        StringBuilder errores = new StringBuilder();
        if (fechaMal) errores.append("· Indica la fecha de la visita.\n");
        if (motivoMal) errores.append("· El motivo es obligatorio.\n");
        if (importeMal) errores.append("· El importe debe ser un número positivo (ej.: 35,50).\n");
        return errores.toString();
    }

    // H7: importe con coma o punto; -1 si no es válido
    private double leerImporte() {
        try {
            double importe = Double.parseDouble(txtImporte.getText().trim().replace(",", "."));
            return importe >= 0 ? importe : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // H7: deja el formulario listo para otra visita
    private void limpiarFormulario() {
        dpFechaVisita.setValue(LocalDate.now());
        txtMotivo.clear();
        txtImporte.clear();
        lblError.setText("");
        marcar(dpFechaVisita, false);
        marcar(txtMotivo, false);
        marcar(txtImporte, false);
    }

    // pone o quita el borde rojo del campo
    private void marcar(Control campo, boolean mal) {
        campo.getStyleClass().remove("campo-error");
        if (mal) {
            campo.getStyleClass().add("campo-error");
        }
    }
}