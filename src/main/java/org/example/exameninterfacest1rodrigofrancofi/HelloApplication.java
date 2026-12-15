package org.example.exameninterfacest1rodrigofrancofi;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    /** Nombre que debe verse en todas las ventanas. Pon tus apellidos completos. */
    public static final String ALUMNO = "Rodrigo Franco";

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader cargador = new FXMLLoader(HelloApplication.class.getResource("view/main-view.fxml"));
        Parent raiz = cargador.load();

        Scene scene = new Scene(raiz, 1000, 650);
        scene.getStylesheets().add(HelloApplication.class.getResource("/estilos.css").toExternalForm());

        stage.getIcons().add(new Image(HelloApplication.class.getResourceAsStream("/logo_app_mascotas_veterinaria.png")));
        stage.setTitle("Clínica Huellas");
        stage.setScene(scene);
        stage.show();
    }
}
