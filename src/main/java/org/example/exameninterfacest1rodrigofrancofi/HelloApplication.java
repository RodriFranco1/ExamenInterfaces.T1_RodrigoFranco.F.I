package org.example.exameninterfacest1rodrigofrancofi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        Label titulo = new Label("Clínica Huellas");
        titulo.getStyleClass().add("subtitulo-seccion");

        Label info = new Label("Estilo común e icono cargados correctamente.");

        VBox box = new VBox(12, titulo, info);
        box.setPadding(new Insets(20));

        Scene scene = new Scene(box, 640, 360);

        URL cssUrl = getClass().getResource("/org/example/exameninterfacest1rodrigofrancofi/estilos.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        URL iconUrl = getClass().getResource("/org/example/exameninterfacest1rodrigofrancofi/logo-huellas.png");
        if (iconUrl != null) {
            stage.getIcons().add(new Image(iconUrl.toExternalForm()));
        }

        stage.setTitle("Clínica Huellas");
        stage.setScene(scene);
        stage.show();
    }
}
