module org.example.exameninterfacest1rodrigofrancofi {
    requires javafx.controls;
    requires javafx.fxml;

    exports org.example.exameninterfacest1rodrigofrancofi;
    opens org.example.exameninterfacest1rodrigofrancofi to javafx.fxml;
    opens org.example.exameninterfacest1rodrigofrancofi.controllers to javafx.fxml;
    opens org.example.exameninterfacest1rodrigofrancofi.models to javafx.base;
}