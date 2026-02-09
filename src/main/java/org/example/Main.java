package org.example;

import br.com.dio.persistence.migrations.MigrationsStrategy;

import java.sql.SQLException;

import static br.com.dio.persistence.config.ConnectionConfig.getConnection;

public class Main {
    public static void main(String[] args) {
        try(var connection = getConnection()){
            new MigrationsStrategy(connection)
                    .executeMigration();
            System.out.println("Conexão com o banco de dados feita com sucesso! 🚀");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}