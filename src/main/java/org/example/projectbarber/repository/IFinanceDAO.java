package org.example.projectbarber.repository;

import org.example.projectbarber.model.Finance;

public interface IFinanceDAO {

     boolean insertFinance(Finance finance, String status_agendamento, Integer id, String formaDePagamento);

}
