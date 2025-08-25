package org.example.projectbarber.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.projectbarber.model.Collaborator;
import org.example.projectbarber.model.Customer;
import org.example.projectbarber.model.Manager;
import org.example.projectbarber.model.Users;
import org.example.projectbarber.services.UserService;
import org.example.projectbarber.utils.ScreenManager;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class RegisterController implements Initializable {
    @FXML
    private TextField emailId;

    @FXML
    private TextField nameId;

    @FXML
    private PasswordField passwordId;

    @FXML
    private TextField telefoneId;

    @FXML
    private ComboBox<String> tipoUser;

    private Users usuarioLogado;

    public void setUsuarioLogado(Users usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    @FXML
    void btnSalvarUsuario(ActionEvent event) {
        if (emailId.getText().trim().isEmpty() || nameId.getText().trim().isEmpty() ||
                passwordId.getText().trim().isEmpty() || tipoUser.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("ATENÇÃO...");
            alert.setHeaderText("Campo obrigatório vazio");
            alert.setContentText("Por favor, preencha todos os campos...");
            alert.showAndWait();
        } else {
            Users user = null;

            switch (tipoUser.getValue()) {
                case "GERENTE":
                    user = new Manager(
                            nameId.getText().trim(),
                            emailId.getText().trim(),
                            passwordId.getText().trim(),
                            telefoneId.getText().trim(),
                            LocalDate.now()
                    );
                    break;
                case "COLABORADOR":
                    user = new Collaborator(
                            nameId.getText().trim(),
                            emailId.getText().trim(),
                            passwordId.getText().trim(),
                            telefoneId.getText().trim(),
                            LocalDate.now()
                    );
                    break;
                case "CLIENTE":
                    user = new Customer(
                            nameId.getText().trim(),
                            emailId.getText().trim(),
                            passwordId.getText().trim(),
                            telefoneId.getText().trim(),
                            LocalDate.now()
                    );
                    break;
                default:
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Erro");
                    alert.setHeaderText("Tipo de usuário inválido");
                    alert.setContentText("Por favor, selecione um tipo de usuário válido.");
                    alert.showAndWait();
                    return;
            }

            try {
                boolean sucesso = userService.createUser(user);
                if (sucesso) {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Sucesso");
                    alert.setHeaderText("Usuário cadastrado");
                    alert.setContentText("O usuário foi cadastrado com sucesso.");
                    alert.showAndWait();

                    screenManager.voltarPaginaPrincipal();

                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Erro");
                    alert.setHeaderText("Usuário já existe");
                    alert.setContentText("Já existe um usuário registrado com este email.");
                    alert.showAndWait();
                }
            } catch (IllegalArgumentException | IOException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erro de Validação");
                alert.setHeaderText("Erro ao cadastrar usuário");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    void btnVltPagina(ActionEvent event) throws IOException {
        screenManager.voltarPaginaPrincipal();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        carregartipos();
    }

    private UserService userService = new UserService();

    private List<String> listaTipoUser = new ArrayList<>();
    private ObservableList<String> obslistUsers;

    private ScreenManager screenManager;

    private void carregartipos() {
        listaTipoUser.add("GERENTE");
        listaTipoUser.add("COLABORADOR");
        listaTipoUser.add("CLIENTE");

        obslistUsers = FXCollections.observableArrayList(listaTipoUser);
        tipoUser.setItems(obslistUsers);

    }

    public ScreenManager getScreenManager() {
        return screenManager;
    }

    public void setScreenManager(ScreenManager screenManager) {
        this.screenManager = screenManager;
    }
}
