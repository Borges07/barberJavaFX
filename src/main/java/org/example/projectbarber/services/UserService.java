package org.example.projectbarber.services;

import org.example.projectbarber.DAO.UserDao;
import org.example.projectbarber.model.Users;

public class UserService {

    private UserDao userDao = new UserDao();

    public boolean createUser(Users user) {
        if (user == null ||
                user.getNome() == null || user.getNome().isBlank() ||
                user.getEmail() == null || user.getEmail().isBlank() ||
                user.getSenha() == null || user.getSenha().isBlank() ||
                user.getTipo() == null || user.getTipo().isBlank()) {

            throw new IllegalArgumentException("Todos os campos obrigatórios devem ser preenchidos.");
        }

        if ("CLIENTE".equalsIgnoreCase(user.getTipo()) &&
                (user.getTelefone() == null || user.getTelefone().isBlank())) {
            throw new IllegalArgumentException("Clientes devem ter telefone.");
        }

        if (userDao.isUserRegistered(user.getEmail())) {
            throw new IllegalArgumentException("Usuário já registrado com este email.");
        }

        return userDao.createUser(user);
    }

    public boolean isEmailCadastrado(String email) {
        return userDao.isUserRegistered(email);
    }
}
