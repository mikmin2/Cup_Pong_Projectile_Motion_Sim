module org.example.projectilemotion {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;


    opens org.example.projectilemotion to javafx.fxml;
    exports org.example.projectilemotion;
}