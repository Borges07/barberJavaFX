package org.example.projectbarber.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import org.example.projectbarber.utils.ScreenManager;

import java.io.IOException;

public class ManagerController {

    @FXML
    void btnControleAgendamento(ActionEvent event) throws IOException {
        screenManager.changeScene("/views/controleDeAgendamentos.fxml");
    }

    @FXML
    void SairParaPaginaDeLogin(ActionEvent event) {
        try {
            screenManager.setUsuarioLogado(null);
            screenManager.changeScene("/views/login.fxml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    void btnPgAgendar(ActionEvent event) throws IOException {

        screenManager.changeScene("/views/agendamentos.fxml");

    }

    @FXML
    void btnFinanceiro(ActionEvent event) throws IOException {

        screenManager.changeScene("/views/financeiro.fxml");
    }

    @FXML
    void btnRegistro(ActionEvent event) throws IOException {
        screenManager.changeScene("/views/register.fxml");
    }

    private ScreenManager screenManager;

    public ScreenManager getScreenManager() {
        return screenManager;
    }

    public void setScreenManager(ScreenManager screenManager) {
        this.screenManager = screenManager;
    }
}
