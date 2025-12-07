package com.livrai.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class AbstractDao {

    private Connection connection;

    private Connection getConnection() {
        if (connection == null) {
            loadDatabase();
        }
        return connection;
    }

    protected <T> T execute(SqlQuery<T> query) {
        try {
            return query.execute(getConnection());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    protected void loadDatabase() {
        try {
            // Charger le driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        try {
            // Connexion à la base livrai avec l'utilisateur Livrai_APP_USER
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/livrai?useSSL=false&serverTimezone=UTC",
                    "Livrai_APP_USER",
                    "Livrai123"
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    protected interface SqlQuery<T> {
        T execute(Connection connection) throws SQLException;
    }

}
