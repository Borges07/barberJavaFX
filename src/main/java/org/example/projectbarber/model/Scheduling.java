package org.example.projectbarber.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Scheduling {

    private int id;
    private int usuarioId;
    private LocalDateTime dataHora;
    private String servico;
    private BigDecimal valor;
    private String status;

    public Scheduling() {
    }

    public Scheduling(int usuarioId, LocalDateTime dataHora, String servico, BigDecimal valor, String status) {
        this.usuarioId = usuarioId;
        this.dataHora = dataHora;
        this.servico = servico;
        this.valor = valor;
        this.status = status;
    }

    public Scheduling(int id, int usuarioId, LocalDateTime dataHora, String servico, BigDecimal valor, String status) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.dataHora = dataHora;
        this.servico = servico;
        this.valor = valor;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getServico() {
        return servico;
    }

    public void setServico(String servico) {
        this.servico = servico;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
