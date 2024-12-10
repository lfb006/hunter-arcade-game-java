module csci205_final_project {
    requires java.naming;
    requires javafx.controls;
    requires javafx.fxml;
    exports org.skeet;
    exports org.skeet.Menu;
    opens org.skeet.Menu to javafx.fxml;
}