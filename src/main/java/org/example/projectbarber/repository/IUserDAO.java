package org.example.projectbarber.repository;

import org.example.projectbarber.model.Users;

import java.sql.SQLException;

public interface IUserDAO {

    boolean createUser(Users users);

    boolean isUserRegistered(String email);

    Users Authentication(String email, String senhaDigitada) throws SQLException;

}
