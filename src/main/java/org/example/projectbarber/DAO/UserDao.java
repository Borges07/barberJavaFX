package org.example.projectbarber.DAO;

import org.example.projectbarber.model.Collaborator;
import org.example.projectbarber.model.Manager;
import org.example.projectbarber.model.Users;
import org.example.projectbarber.repository.IUserDAO;

import java.sql.*;

public class UserDao extends GerencDao implements IUserDAO {

    @Override
    public boolean createUser(Users users) {
        String sql = "INSERT INTO usuarios (nome, email, senha, tipo, telefone) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement prStmt = conn.prepareStatement(sql)) {

            prStmt.setString(1, users.getNome());
            prStmt.setString(2, users.getEmail());
            prStmt.setString(3, users.getSenha());
            prStmt.setObject(4, users.getTipo(), java.sql.Types.OTHER);

            if ("CLIENTE".equalsIgnoreCase(users.getTipo())) {
                prStmt.setString(5, users.getTelefone());
            } else {
                prStmt.setNull(5, java.sql.Types.VARCHAR);
            }

            int resultado = prStmt.executeUpdate();
            return resultado > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean isUserRegistered(String email) {
        String sql = "SELECT id FROM usuarios WHERE email = ?";

        try (Connection conn = getConnection();
             PreparedStatement prStmt = conn.prepareStatement(sql)) {

            prStmt.setString(1, email);
            ResultSet rs = prStmt.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public Users Authentication(String email, String senhaDigitada) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE email = ?";

        try (Connection conn = getConnection(); PreparedStatement prStmt = conn.prepareStatement(sql)) {
            prStmt.setString(1, email);
            ResultSet rs = prStmt.executeQuery();

            if (rs.next()) {
                String senhaDoBanco = rs.getString("senha");

                if (senhaDigitada.equals(senhaDoBanco)) {
                    String tipo = rs.getString("tipo");
                    Users user;


                    if ("GERENTE".equals(tipo)) {
                        user = new Manager();
                    } else {
                        user = new Collaborator();
                    }


                    user.setId(rs.getInt("id"));
                    user.setNome(rs.getString("nome"));
                    user.setEmail(rs.getString("email"));
                    user.setSenha(senhaDoBanco);
                    user.setTipo(tipo);
                    return user;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

}
