/*
 * Course: CSC-1120 - 131
 * Lab 8 - Auto Complete
 * TestSuite
 * Name: korvan nameni
 * Last Updated: 12/2/25
 */
package namenik.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * AutoCompleterDriver
 */
public class Launcher extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader flx = new FXMLLoader(getClass().getResource("autocompleter.fxml"));
        Parent root = flx.load();
        Scene s = new Scene(root);
        stage.setScene(s);
        stage.setTitle("Welcome to the Auto completer final!");
        stage.show();
    }

}
