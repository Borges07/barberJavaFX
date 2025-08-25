package org.example.projectbarber.services;

import org.example.projectbarber.model.Finance;

import java.math.BigDecimal;
import java.util.List;

public class FinanceService {

    BigDecimal soma = BigDecimal.ZERO;

    int i = 0;

    public BigDecimal calcularMedia(List<Finance> financeList) {
        BigDecimal soma = BigDecimal.ZERO;
        int i = 0;

        for (Finance finance : financeList) {
            if (finance.getValorPago() != null) {
                soma = soma.add(finance.getValorPago());
                i++;
            }
        }

        if (i == 0) {
            return BigDecimal.ZERO;
        }

        return soma.divide(BigDecimal.valueOf(i), 2, BigDecimal.ROUND_HALF_UP);
    }


}
