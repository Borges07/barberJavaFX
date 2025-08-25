package org.example.projectbarber.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.projectbarber.controllers.*;
import org.example.projectbarber.model.Collaborator;
import org.example.projectbarber.model.Manager;
import org.example.projectbarber.model.Users;

import java.io.IOException;

public class ScreenManager {
    private final Stage primaryStage;

    private Users usuarioLogado;

    public ScreenManager(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void setUsuarioLogado(Users usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    public Users getUsuarioLogado() {
        return usuarioLogado;
    }

    public void changeScene(String fxmlPath) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent root = fxmlLoader.load();

        Object controller = fxmlLoader.getController();
        if (controller instanceof LoginController loginController) {
            loginController.setScreenManager(this);
        } else if (controller instanceof RegisterController registerController) {
            registerController.setScreenManager(this);
            registerController.setUsuarioLogado(usuarioLogado);
        } else if (controller instanceof ManagerController managerController) {
            managerController.setScreenManager(this);
        } else if (controller instanceof SchedulingController schedulingController) {
            schedulingController.setScreenManager(this);
            schedulingController.setUsuarioLogado(usuarioLogado);
        } else if (controller instanceof SchedulingControlPanelController schedulingControlPanelController) {
            schedulingControlPanelController.setScreenManager(this);
            schedulingControlPanelController.setUsuarioLogado(usuarioLogado);
        } else if (controller instanceof FinanceController financeController) {
            financeController.setScreenManager(this);
            financeController.setUsuarioLogado(usuarioLogado);
        } else if (controller instanceof ControllerCollaborador colaboradorController) {
            colaboradorController.setScreenManager(this);
        }


        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void changeSceneWithUser(String fxmlPath, Users usuarioLogado) throws IOException {
        this.usuarioLogado = usuarioLogado;
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent root = fxmlLoader.load();

        Object controller = fxmlLoader.getController();
        if (controller instanceof LoginController loginController) {
            loginController.setScreenManager(this);
        } else if (controller instanceof RegisterController registerController) {
            registerController.setScreenManager(this);
            registerController.setUsuarioLogado(usuarioLogado);
        } else if (controller instanceof ManagerController managerController) {
            managerController.setScreenManager(this);
        } else if (controller instanceof SchedulingController schedulingController) {
            schedulingController.setScreenManager(this);
            schedulingController.setUsuarioLogado(usuarioLogado);
        } else if (controller instanceof ControllerCollaborador colaboradorController) {
            colaboradorController.setScreenManager(this);
        }


        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    public void voltarPaginaPrincipal() throws IOException {
        if (usuarioLogado == null) {
            System.out.println(usuarioLogado);
            changeScene("/views/login.fxml");
            return;
        }

        if (usuarioLogado instanceof Manager) {
            changeScene("/views/gerente.fxml");
        } else if (usuarioLogado instanceof Collaborator) {
            changeScene("/views/inicio.fxml");
        }
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }
}
