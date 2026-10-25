module com.duoc.registrosdeproductos {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.duoc.registrosdeproductos to javafx.fxml;
    exports com.duoc.registrosdeproductos;
}