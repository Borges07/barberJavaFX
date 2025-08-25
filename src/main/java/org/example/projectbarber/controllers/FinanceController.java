package org.example.projectbarber.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.projectbarber.DAO.FinanceDAO;
import org.example.projectbarber.model.Finance;
import org.example.projectbarber.model.Users;
import org.example.projectbarber.utils.ScreenManager;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class FinanceController {

    @FXML
    private TableColumn<Finance, Integer> codigoId;

    @FXML
    private TableColumn<Finance, LocalDateTime> dataPgId;

    @FXML
    private TableColumn<Finance, String> formaDePgId;

    @FXML
    private TableColumn<Finance, BigDecimal> ValorId;

    @FXML
    private DatePicker dataPickerId;

    @FXML
    private Label labelMedia;

    //@FXML
    //private TableColumn<Finance, Double> mediaId;

    @FXML
    void realizarFiltroMedia(ActionEvent event) {
        if (dataPickerId.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Atenção", "Selecione uma data antes de calcular a média.");
            return;
        }

        int mes = dataPickerId.getValue().getMonthValue();
        int ano = dataPickerId.getValue().getYear();

        BigDecimal media = financeDAO.calcularMediaPorMesEAno(mes, ano);

        labelMedia.setText("Média: R$ " + media.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
    }


    @FXML
    private TableView<Finance> tabeleViewId;

    private final FinanceDAO financeDAO = new FinanceDAO();
    private ObservableList<Finance> listaFinance = FXCollections.observableArrayList();
    private ScreenManager screenManager;
    private Users usuarioLogado;

    @FXML
    public void initialize() {

        codigoId.setCellValueFactory(new PropertyValueFactory<>("id"));
        dataPgId.setCellValueFactory(new PropertyValueFactory<>("dataPagamento"));
        formaDePgId.setCellValueFactory(new PropertyValueFactory<>("formaPagamento"));
        ValorId.setCellValueFactory(new PropertyValueFactory<>("valorPago"));
        //mediaId.setCellValueFactory(new PropertyValueFactory<>("media"));

        carregarTabela();
    }

    @FXML
    void voltarPgn(ActionEvent event) throws IOException {
        screenManager.voltarPaginaPrincipal();
    }

    private void carregarTabela() {
        listaFinance.clear();
        listaFinance.addAll(financeDAO.carregarFinance());
        tabeleViewId.setItems(listaFinance);
    }

    public void setUsuarioLogado(Users usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    @FXML
    void atualizarTabela(ActionEvent event) {
        carregarTabela();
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
