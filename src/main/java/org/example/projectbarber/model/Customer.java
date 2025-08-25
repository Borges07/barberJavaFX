package org.example.projectbarber.model;

import java.time.LocalDate;

public class Customer extends Users {

    public Customer(String nome, String email, String senha, String telefone, LocalDate dataCadastro) {
        super(nome, email, senha, "CLIENTE", telefone, dataCadastro);
    }

    public Customer() {
        super();
        this.tipo = "CLIENTE";
    }

    @Override
    public boolean podeAcessarFinanceiro() {
        return false;
    }

    @Override
    public boolean podeGerenciarUsuarios() {
        return false;
    }

    @Override
    public boolean podeAgendar() {
        return true;
    }
}
