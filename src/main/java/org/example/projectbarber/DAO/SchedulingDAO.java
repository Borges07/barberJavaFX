package org.example.projectbarber.DAO;

import jdk.jshell.spi.SPIResolutionException;
import org.example.projectbarber.model.Scheduling;
import org.example.projectbarber.repository.ISchedulingDAO;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SchedulingDAO extends GerencDao implements ISchedulingDAO {

    private FinanceDAO financeDAO;

    @Override
    public void crateScheduling(Scheduling scheduling) {
        String sql = "INSERT INTO agendamentos (usuario_id, data_hora, servico, valor, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement prStmt = conn.prepareStatement(sql)) {

            prStmt.setInt(1, scheduling.getUsuarioId());
            prStmt.setTimestamp(2, Timestamp.valueOf(scheduling.getDataHora()));
            prStmt.setString(3, scheduling.getServico());
            prStmt.setBigDecimal(4, scheduling.getValor());
            prStmt.setObject(5, scheduling.getStatus(), java.sql.Types.OTHER);

            int resultado = prStmt.executeUpdate();
            if (resultado > 0)
                System.out.println("Deu certo o agendamento");
            else System.out.println("deu errado o agendamento");

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    @Override
    public Integer getIdByEmail(String email) {
        String sql = "SELECT id FROM usuarios WHERE email = ?";

        try (Connection conn = getConnection();
             PreparedStatement prStmt = conn.prepareStatement(sql)) {

            prStmt.setString(1, email);
            ResultSet rs = prStmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    public boolean updateAgendamento(String statusAgendamento, Integer id) {
        String sql = "UPDATE AGENDAMENTOS SET status = ? WHERE id = ?";

        try (Connection conn = getConnection(); PreparedStatement prStmt = conn.prepareStatement(sql)) {
            prStmt.setObject(1, statusAgendamento, java.sql.Types.OTHER);
            prStmt.setInt(2, id);

            int rowsUpdated = prStmt.executeUpdate();


            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public String getStatusById(Integer idAgendamento) {
        String sql = "SELECT status FROM agendamentos WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement prStmt = conn.prepareStatement(sql)) {

            prStmt.setInt(1, idAgendamento);
            ResultSet rs = prStmt.executeQuery();

            if (rs.next()) {
                return rs.getString("status");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    public List<Scheduling> carregarAgendamentos() {
        List<Scheduling> agendamentos = new ArrayList<>();
        String sql = "SELECT id, usuario_id, data_hora, servico, valor, status FROM agendamentos";

        try (Connection conn = getConnection();
             PreparedStatement prStmt = conn.prepareStatement(sql);
             ResultSet rs = prStmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                Integer usuarioId = rs.getObject("usuario_id", Integer.class);

                Timestamp dataHora = rs.getTimestamp("data_hora");
                String servico = rs.getString("servico");
                BigDecimal valor = rs.getBigDecimal("valor");
                String status = rs.getString("status");


                Scheduling scheduling = new Scheduling(id, usuarioId, dataHora.toLocalDateTime(), servico, valor, status);
                System.out.println("Adicionando Scheduling: " + scheduling.getId());
                agendamentos.add(scheduling);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return agendamentos;
    }

    public Scheduling getSchedulingById(Integer id) {
        String sql = "SELECT id, usuario_id, data_hora, servico, valor, status FROM agendamentos WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement prStmt = conn.prepareStatement(sql)) {

            prStmt.setInt(1, id);
            ResultSet rs = prStmt.executeQuery();

            if (rs.next()) {
                int schedulingId = rs.getInt("id");
                Integer usuarioId = rs.getObject("usuario_id", Integer.class);
                Timestamp dataHora = rs.getTimestamp("data_hora");
                String servico = rs.getString("servico");
                BigDecimal valor = rs.getBigDecimal("valor");
                String status = rs.getString("status");

                return new Scheduling(schedulingId, usuarioId, dataHora.toLocalDateTime(), servico, valor, status);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }



}

