package org.example.projectbarber.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public abstract class GerencDao {

    protected Connection getConnection() throws SQLException {
        return ConnectionFactory.getConnection();
    }

    protected void CloseResources(Connection conn, PreparedStatement prStmt, ResultSet rs) {
        try {

            if (conn != null) conn.close();
            if (rs != null) rs.close();
            if (prStmt != null) prStmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}
