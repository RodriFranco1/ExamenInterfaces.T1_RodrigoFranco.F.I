package org.example.exameninterfacest1rodrigofrancofi.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.example.exameninterfacest1rodrigofrancofi.HelloApplication;
import org.example.exameninterfacest1rodrigofrancofi.data.ClinicaRepository;
import org.example.exameninterfacest1rodrigofrancofi.models.Mascota;

import java.time.LocalDate;

// Ventana de alta de mascota (modal)
public class AltaMascotasController {

    @FXML private ImageView imgLogo;
    @FXML private Label lblAlumno;
    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cmbEspecie;
    @FXML private DatePicker dpFechaNacimiento;
    @FXML private TextField txtDueno;
    @FXML private TextField txtTelefono;
    @FXML private Label lblError;

    private final ClinicaRepository repo = ClinicaRepository.getInstancia();

    // ejecuta tras cargar
    @FXML
    private void initialize() {
        imgLogo.setImage(new Image(getClass().getResourceAsStream("/logo_app_mascotas_veterinaria.png")));
        lblAlumno.setText(HelloApplication.ALUMNO);
        cmbEspecie.getItems().addAll(ClinicaRepository.ESPECIES);
    }

    // H5: valida y da de alta la mascota
    @FXML
    private void onGuardarClick() {
        String errores = validar();
        if (!errores.isEmpty()) {
            lblError.setText(errores);
            return;
        }

        repo.addMascota(new Mascota(
                txtNombre.getText().trim(),
                cmbEspecie.getValue(),
                dpFechaNacimiento.getValue(), // puede estar vacía
                txtDueno.getText().trim(),
                txtTelefono.getText().trim()));
        cerrar();
    }

    @FXML
    private void onCancelarClick() {
        cerrar();
    }

    // revisa todos los campos aunque el primero ya tenga error
    private String validar() {
        boolean nombreMal = txtNombre.getText().isBlank();
        boolean especieMal = cmbEspecie.getValue() == null;
        boolean duenoMal = txtDueno.getText().isBlank();
        boolean telefonoMal = !txtTelefono.getText().isBlank() && !txtTelefono.getText().trim().matches("\\d+");
        boolean fechaMal = dpFechaNacimiento.getValue() != null && dpFechaNacimiento.getValue().isAfter(LocalDate.now());

        marcar(txtNombre, nombreMal);
        marcar(cmbEspecie, especieMal);
        marcar(txtDueno, duenoMal);
        marcar(txtTelefono, telefonoMal);
        marcar(dpFechaNacimiento, fechaMal);

        StringBuilder errores = new StringBuilder();
        if (nombreMal) errores.append("· El nombre es obligatorio.\n");
        if (especieMal) errores.append("· Elige una especie.\n");
        if (duenoMal) errores.append("· El nombre del dueño es obligatorio.\n");
        if (telefonoMal) errores.append("· El teléfono solo admite números.\n");
        if (fechaMal) errores.append("· La fecha de nacimiento no puede ser futura.\n");
        return errores.toString();
    }

    // pone o quita el borde rojo del campo
    private void marcar(Control campo, boolean mal) {
        campo.getStyleClass().remove("campo-error");
        if (mal) {
            campo.getStyleClass().add("campo-error");
        }
    }

    // cierra esta ventana y vuelve a la principal
    private void cerrar() {
        ((Stage) lblError.getScene().getWindow()).close();
    }
}
