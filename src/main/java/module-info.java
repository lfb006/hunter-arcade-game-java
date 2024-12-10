module csci205_final_project {
    requires java.naming;
    requires javafx.controls;
    requires javafx.fxml;
    exports org.skeet;
    exports org.skeet.models;
    exports org.skeet.controllers;
    opens org.skeet.controllers to javafx.fxml;
}