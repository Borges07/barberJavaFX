package org.example.projectbarber.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.projectbarber.DAO.SchedulingDAO;
import org.example.projectbarber.model.Scheduling;
import org.example.projectbarber.model.Users;
import org.example.projectbarber.utils.ScreenManager;
import org.w3c.dom.ls.LSOutput;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class SchedulingController {

    @FXML
    private TextField EmailAgdId;

    private ScreenManager screenManager;

    @FXML
    private TextField valorAgdId;

    @FXML
    private ComboBox<String> tipoServiçoBox;

    @FXML
    private DatePicker datePicker;

    private final SchedulingDAO schedulingDAO = new SchedulingDAO();

    private Users usuarioLogado;

    public void setUsuarioLogado(Users usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    @FXML
    public void initialize() {
        tipoServiçoBox.getItems().addAll("Corte de Cabelo", "Barba", "Corte + Barba");
    }

    @FXML
    private TextField horaAgdId;

    @FXML
    private void btnSlvRegistro() {
        try {
            String email = EmailAgdId.getText();
            String servico = tipoServiçoBox.getValue();
            String valorTexto = valorAgdId.getText();
            LocalDate dataSelecionada = datePicker.getValue();
            String horaTexto = horaAgdId.getText().trim();

            if (email.isEmpty() || servico == null || valorTexto.isEmpty() || dataSelecionada == null || horaTexto.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Erro", "Preencha todos os campos.");
                return;
            }

            if (!horaTexto.matches("\\d{2}:\\d{2}")) {
                showAlert(Alert.AlertType.ERROR, "Erro", "Formato de hora inválido. Use HH:mm.");
                return;
            }

            LocalTime hora;
            try {
                hora = LocalTime.parse(horaTexto);
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Erro", "Formato de hora inválido. Use HH:mm.");
                return;
            }

            Integer usuarioId = schedulingDAO.getIdByEmail(email);
            if (usuarioId == null) {
                showAlert(Alert.AlertType.ERROR, "Erro", "Usuário não encontrado com o e-mail informado.");
                return;
            }

            BigDecimal valor = new BigDecimal(valorTexto);
            LocalDateTime dataHora = LocalDateTime.of(dataSelecionada, hora);

            Scheduling scheduling = new Scheduling();
            scheduling.setUsuarioId(usuarioId);
            scheduling.setServico(servico);
            scheduling.setValor(valor);
            scheduling.setDataHora(dataHora);
            scheduling.setStatus("AGENDADO");

            schedulingDAO.crateScheduling(scheduling);
            showAlert(Alert.AlertType.INFORMATION, "Sucesso", "Agendamento realizado com sucesso!");

            clearFields();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erro", "Erro ao salvar agendamento.");
        }
    }

    @FXML
    private void btnVltPagina2() throws IOException {
        screenManager.voltarPaginaPrincipal();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearFields() {
        EmailAgdId.clear();
        valorAgdId.clear();
        tipoServiçoBox.getSelectionModel().clearSelection();
        datePicker.setValue(null);
        horaAgdId.clear();
    }

    public void setScreenManager(ScreenManager screenManager) {
        this.screenManager = screenManager;

    }

}
