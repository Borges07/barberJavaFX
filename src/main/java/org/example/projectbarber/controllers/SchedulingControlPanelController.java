package org.example.projectbarber.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.projectbarber.DAO.FinanceDAO;
import org.example.projectbarber.DAO.SchedulingDAO;
import org.example.projectbarber.model.Finance;
import org.example.projectbarber.model.Scheduling;  // Classe de modelo Scheduling
import org.example.projectbarber.model.Users;
import org.example.projectbarber.utils.ScreenManager;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SchedulingControlPanelController {

    @FXML
    private ComboBox<String> boxStatusScheduling;

    @FXML
    private Button btnDefinirId;

    @FXML
    private TextField idTextFieldCodigoSch;

    @FXML
    private TableView<Scheduling> tabelaAgendamentos;

    @FXML
    private TableColumn<Scheduling, Integer> cdId;

    @FXML
    private TableColumn<Scheduling, String> dataID;

    @FXML
    private TableColumn<Scheduling, String> serviçoID;

    @FXML
    private TableColumn<Scheduling, String> statudId;

    @FXML
    private TableColumn<Scheduling, BigDecimal> valorId;

    @FXML
    private ComboBox<String> boxPagamento;

    private final SchedulingDAO schedulingDAO = new SchedulingDAO();

    private ScreenManager screenManager;

    private Users usuarioLogado;

    private Finance finance = new Finance();

    private Scheduling scheduling = new Scheduling();

    private ObservableList<Scheduling> listaAgendamentos = FXCollections.observableArrayList();

    private FinanceDAO financeDAO = new FinanceDAO();

    public void setUsuarioLogado(Users usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    @FXML
    void VoltarPaginaDeControle(ActionEvent event) throws IOException {
        if (usuarioLogado == null) {
            showAlert(Alert.AlertType.ERROR, "Erro", "Usuário não autenticado. Redirecionando para a tela de login.");
            screenManager.changeScene("/views/login.fxml");
        } else {
            screenManager.voltarPaginaPrincipal();
        }
    }

    @FXML
    public void initialize() {
        cdId.setCellValueFactory(new PropertyValueFactory<>("id"));
        statudId.setCellValueFactory(new PropertyValueFactory<>("status"));
        serviçoID.setCellValueFactory(new PropertyValueFactory<>("servico"));
        dataID.setCellValueFactory(new PropertyValueFactory<>("dataHora"));
        valorId.setCellValueFactory(new PropertyValueFactory<>("valor"));

        carregarTabela();

        boxStatusScheduling.getItems().addAll("AGENDADO", "CONCLUIDO", "CANCELADO");
        boxPagamento.getItems().addAll("DINHEIRO", "CARTAO", "PIX");
    }

    private void carregarTabela() {
        listaAgendamentos.clear();

        listaAgendamentos.addAll(schedulingDAO.carregarAgendamentos());

        tabelaAgendamentos.setItems(listaAgendamentos);
    }

    @FXML
    void setStatusScheduling(ActionEvent event) {
        String statusSelecionado = boxStatusScheduling.getValue();
        String idTexto = idTextFieldCodigoSch.getText().trim();

        if (statusSelecionado == null || idTexto.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Erro", "Preencha o código do agendamento e selecione um status.");
            return;
        }

        int idAgendamento;
        try {
            idAgendamento = Integer.parseInt(idTexto);
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Erro", "O código do agendamento deve ser um número.");
            return;
        }

        int idUser = usuarioLogado.getId();

        System.out.println("log do id user logado: " + idUser);

        boolean atualizado = schedulingDAO.updateAgendamento(statusSelecionado, idAgendamento);

        scheduling = schedulingDAO.getSchedulingById(idAgendamento);


        //String tipoStatus = schedulingDAO.getStatusById(idAgendamento);

        if (statusSelecionado.equalsIgnoreCase("CONCLUIDO")) {
            String formaDePagamento = boxPagamento.getValue();

            if (scheduling != null) {

                finance.setId(scheduling.getId());
                finance.setAgendamentoId(scheduling.getId());
                finance.setDataPagamento(LocalDateTime.now());
                finance.setValorPago(scheduling.getValor());
                finance.setFormaPagamento(formaDePagamento);
            } else {
                System.out.println("Agendamento não encontrado.");
            }

            financeDAO.insertFinance(finance, statusSelecionado, idUser, formaDePagamento);
            System.out.println("Deu bom financeiro fiote");

        } else if (statusSelecionado.equalsIgnoreCase("AGENDADO")) {
            String formaDePagamento = boxPagamento.getValue();

            if (scheduling != null) {

                finance.setId(scheduling.getId());
                finance.setAgendamentoId(scheduling.getId());
                finance.setDataPagamento(LocalDateTime.now());
                finance.setValorPago(scheduling.getValor());
                finance.setFormaPagamento(formaDePagamento);
            } else {
                System.out.println("Agendamento não encontrado.");
            }

            financeDAO.insertFinance(finance, statusSelecionado, idUser, formaDePagamento);
            System.out.println("Deu bom financeiro fiote 2");

        } else if (statusSelecionado.equalsIgnoreCase("CANCELADO")) {
            String formaDePagamento = boxPagamento.getValue();

            if (scheduling != null) {

                finance.setId(scheduling.getId());
                finance.setAgendamentoId(scheduling.getId());
                finance.setDataPagamento(LocalDateTime.now());
                finance.setValorPago(scheduling.getValor());
                finance.setFormaPagamento(formaDePagamento);
            } else {
                System.out.println("Agendamento não encontrado.");
            }

            financeDAO.insertFinance(finance, statusSelecionado, idUser, formaDePagamento);
            System.out.println("Deu bom financeiro fiote 2");
        } else {
            throw new RuntimeException("erro de registro no finance");

        }


        if (atualizado) {
            showAlert(Alert.AlertType.INFORMATION, "Sucesso", "Status atualizado com sucesso.");
            carregarTabela();
        } else {
            showAlert(Alert.AlertType.ERROR, "Erro", "Falha ao atualizar o status. Verifique se o ID existe.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public ScreenManager getScreenManager() {
        return screenManager;
    }

    public void setScreenManager(ScreenManager screenManager) {
        this.screenManager = screenManager;
    }
}
