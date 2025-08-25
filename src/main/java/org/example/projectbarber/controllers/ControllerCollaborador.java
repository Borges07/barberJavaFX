package org.example.projectbarber.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import org.example.projectbarber.utils.ScreenManager;

import java.io.IOException;

public class ControllerCollaborador {

    private ScreenManager screenManager;

    @FXML
    void btnPgAgendarColab(ActionEvent event) throws IOException {
        screenManager.changeScene("/views/agendamentos.fxml");
    }

    @FXML
    void saiPagianaDeLogin(ActionEvent event) {
        try {
            screenManager.setUsuarioLogado(null);
            screenManager.changeScene("/views/login.fxml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnRegistroColab(ActionEvent event) throws IOException {
        screenManager.changeScene("/views/register.fxml");
    }

    public void setScreenManager(ScreenManager screenManager) {
        this.screenManager = screenManager;

    }

}
