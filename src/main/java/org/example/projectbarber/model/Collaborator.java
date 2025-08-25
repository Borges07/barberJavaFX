package org.example.projectbarber.model;

import java.time.LocalDate;

public class Collaborator extends Users {

    public Collaborator(String nome, String email, String senha, String telefone, LocalDate dataCadastro) {
        super(nome, email, senha, "COLABORADOR", telefone, dataCadastro);
    }

    public Collaborator() {
        super();
        this.tipo = "COLABORADOR";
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
