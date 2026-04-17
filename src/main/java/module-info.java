module com.mycompany.exercicio4 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.exercicio4 to javafx.fxml;
    exports com.mycompany.exercicio4;
}
