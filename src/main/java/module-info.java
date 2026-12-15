module org.example.exameninterfacest1rodrigofrancofi {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.exameninterfacest1rodrigofrancofi to javafx.fxml;
    exports org.example.exameninterfacest1rodrigofrancofi;
}