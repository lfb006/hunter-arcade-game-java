/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jameson McParland
 * Section: 9 --> 9:50
 * Date: 12/5/2024
 * Time: 1:00 PM
 *
 * Project: csci205_final_project
 * Package: org.skeet.End
 * Class: EndController
 *
 * Description:
 *
 * ****************************************
 */
package org.skeet.End;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class EndController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnPlayAgain;

    @FXML
    private Label lblScore;

    @FXML
    private TextField txtfieldScore;

    @FXML
    void initialize() {
        assert btnPlayAgain != null : "fx:id=\"btnPlayAgain\" was not injected: check your FXML file 'end.fxml'.";
        assert lblScore != null : "fx:id=\"lblScore\" was not injected: check your FXML file 'end.fxml'.";
        assert txtfieldScore != null : "fx:id=\"txtfieldScore\" was not injected: check your FXML file 'end.fxml'.";

    }

}
