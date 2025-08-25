package org.example.projectbarber.model;

import java.time.LocalDate;

public class Manager extends Users {

    public Manager(String nome, String email, String senha, String telefone, LocalDate dataCadastro) {
        super(nome, email, senha, "MANAGER", telefone, dataCadastro);
    }

    public Manager() {
        super();
        this.tipo = "MANAGER";
    }

    @Override
    public boolean podeAcessarFinanceiro() {
        return true;
    }

    @Override
    public boolean podeGerenciarUsuarios() {
        return true;
    }

    @Override
    public boolean podeAgendar() {
        return true;
    }
}
