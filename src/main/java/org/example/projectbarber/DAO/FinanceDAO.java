package org.example.projectbarber.DAO;


import org.example.projectbarber.model.Finance;
import org.example.projectbarber.repository.IFinanceDAO;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FinanceDAO extends GerencDao implements IFinanceDAO {

    private SchedulingDAO schedulingDAO = new SchedulingDAO();

    @Override
    public boolean insertFinance(Finance finance, String statusAgandamento, Integer id, String formaDePagamento) {
        String sql = "INSERT INTO financeiro (agendamento_id, data_pagamento, valor_pago, forma_pagamento) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection(); PreparedStatement prStmt = conn.prepareStatement(sql)) {

            prStmt.setInt(1, id);
            prStmt.setTimestamp(2, Timestamp.valueOf(finance.getDataPagamento()));
            prStmt.setBigDecimal(3, finance.getValorPago());
            prStmt.setObject(4, finance.getFormaPagamento(), java.sql.Types.OTHER);

            int rs = prStmt.executeUpdate();
            return rs > 0;


        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    public List<Finance> carregarFinance() {
        List<Finance> financeList = new ArrayList<>();
        String sql = "SELECT id, data_pagamento, forma_pagamento, valor_pago FROM financeiro";

        try (Connection conn = getConnection();
             PreparedStatement prStmt = conn.prepareStatement(sql);
             ResultSet rs = prStmt.executeQuery()) {

            while (rs.next()) {
                int codigo = rs.getInt("id");
                LocalDateTime dataPagamento = rs.getTimestamp("data_pagamento").toLocalDateTime();
                String formaPagamento = rs.getString("forma_pagamento");
                BigDecimal valor = rs.getBigDecimal("valor_pago");
                //double media = rs.getDouble("media");

                Finance finance = new Finance(codigo, dataPagamento, valor, formaPagamento);
                financeList.add(finance);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return financeList;
    }


//    public List<Finance> financeListMedia() {
//        List<Finance> financeList = new ArrayList<>();
//        String sql = "SELECT id, agendamento_id, data_pagamento, forma_pagamento, valor_pago FROM financeiro";
//
//        try (Connection conn = getConnection();
//             PreparedStatement prStmt = conn.prepareStatement(sql);
//             ResultSet rs = prStmt.executeQuery()) {
//
//            while (rs.next()) {
//                int id = rs.getInt("id");
//                int agendamentoId = rs.getInt("agendamento_id");
//                LocalDateTime dataPagamento = rs.getTimestamp("data_pagamento").toLocalDateTime();
//                String formaPagamento = rs.getString("forma_pagamento");
//                BigDecimal valor = rs.getBigDecimal("valor_pago");
//
//                Finance finance = new Finance(id, agendamentoId, dataPagamento, valor, formaPagamento);
//                financeList.add(finance);
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//
//        return financeList;
//    }

    public BigDecimal calcularMediaPorMesEAno(int mes, int ano) {
        String sql = "SELECT AVG(valor_pago) AS media FROM financeiro WHERE EXTRACT(MONTH FROM data_pagamento) = ? AND EXTRACT(YEAR FROM data_pagamento) = ?";

        try (Connection conn = getConnection();
             PreparedStatement prStmt = conn.prepareStatement(sql)) {

            prStmt.setInt(1, mes);
            prStmt.setInt(2, ano);

            try (ResultSet rs = prStmt.executeQuery()) {
                if (rs.next()) {
                    BigDecimal media = rs.getBigDecimal("media");
                    return media != null ? media : BigDecimal.ZERO;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return BigDecimal.ZERO;
    }



}