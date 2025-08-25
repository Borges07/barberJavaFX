package org.example.projectbarber;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.projectbarber.controllers.LoginController;
import org.example.projectbarber.utils.ScreenManager;

import java.io.IOException;


public class

 ClassMain extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/views/Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());

        LoginController loginController = fxmlLoader.getController();
        ScreenManager screenManager = new ScreenManager(primaryStage);
        loginController.setScreenManager(screenManager);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
