package org.example.exameninterfacest1rodrigofrancofi;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    public static final String ALUMNO = "Rodrigo Franco";

    @Override
    public void start(Stage stage) {
        Parent raiz = cargarVista("main-view.fxml").getRoot();

        Scene escena = new Scene(raiz, 1000, 650);
        escena.getStylesheets().add(css());

        stage.getIcons().add(logo());
        stage.setTitle("Clínica Huellas");
        stage.setScene(escena);
        stage.show();
    }

    // carga un FXML de la carpeta view y devuelve el cargador (para tener el controlador)
    public static FXMLLoader cargarVista(String fxml) {
        try {
            FXMLLoader cargador = new FXMLLoader(HelloApplication.class.getResource("view/" + fxml));
            cargador.load();
            return cargador;
        } catch (IOException e) {
            throw new RuntimeException("No se puede cargar la vista " + fxml, e);
        }
    }

    // abre una ventana modal: hasta que no se cierra, no se puede usar la principal
    public static void mostrarModal(FXMLLoader cargador, String titulo) {
        Stage ventana = new Stage();
        ventana.initModality(Modality.APPLICATION_MODAL);
        ventana.setTitle(titulo);
        ventana.getIcons().add(logo());

        Scene escena = new Scene(cargador.getRoot());
        escena.getStylesheets().add(css());

        ventana.setScene(escena);
        ventana.showAndWait();
    }

    private static String css() {
        return HelloApplication.class.getResource("/estilos.css").toExternalForm();
    }

    private static Image logo() {
        return new Image(HelloApplication.class.getResourceAsStream("/logo_app_mascotas_veterinaria.png"));
    }
}
