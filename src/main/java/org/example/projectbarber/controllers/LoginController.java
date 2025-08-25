package org.example.projectbarber.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import org.example.projectbarber.DAO.UserDao;
import org.example.projectbarber.model.Users;
import org.example.projectbarber.utils.ScreenManager;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    private ScreenManager screenManager;

    @FXML
    private TextField emailTextField;

    @FXML
    private Button loginBtn;

    @FXML
    private PasswordField passwordTextFiled;

    @FXML
    private Button registerBtn;

    @FXML
    private Label labelAlert;

    @FXML
    void loginBtn(ActionEvent event) throws InterruptedException, IOException {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        if (emailTextField.getText().isBlank() && passwordTextFiled.getText().isBlank()) {
            //labelAlert.setText("Entre com o username e senha");
            alert.setTitle("Aviso");
            alert.setHeaderText("Atenção!");
            alert.setContentText("Preencha todos o campos ou verifique os dados.");
            alert.showAndWait();
        } else {

            Users usuario = autenticar(emailTextField.getText(), passwordTextFiled.getText());

            if (usuario != null) {
                labelAlert.setText("Entrando...");
                Thread.sleep(2212);

                screenManager.setUsuarioLogado(usuario);

                if ("GERENTE".equals(usuario.getTipo())) {
                    screenManager.changeScene("/views/gerente.fxml");
                } else if ("COLABORADOR".equals(usuario.getTipo())) {
                    screenManager.changeScene("/views/inicio.fxml");
                }
            } else {
                alert.setTitle("Erro");
                alert.setHeaderText("Credenciais inválidas");
                alert.setContentText("O email ou senha fornecidos estão incorretos.");
                alert.showAndWait();
            }
        }
    }

    private Users autenticar(String email, String senhaDigitada) {
        UserDao userDao = new UserDao();
        try {
            return userDao.Authentication(email, senhaDigitada);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

//    @FXML
//    void registerBtn(ActionEvent event) throws IOException {
//        screenManager.changeScene("/views/register.fxml");
//    }


    public ScreenManager getScreenManager() {
        return screenManager;
    }

    public void setScreenManager(ScreenManager screenManager) {
        this.screenManager = screenManager;
    }


}
