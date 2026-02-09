package br.com.dio.persistence.migrations;

import liquibase.Liquibase;
import liquibase.database.jvm.JdbcConnection;
import liquibase.exception.LiquibaseException;
import liquibase.resource.ClassLoaderResourceAccessor;
import lombok.AllArgsConstructor;

import java.sql.Connection;
import java.sql.SQLException;

@AllArgsConstructor
public class MigrationsStrategy {

    private final Connection connection;

    public void executeMigration() {

        try (JdbcConnection jdbcConnection = new JdbcConnection(connection)) {

            Liquibase liquibase = new Liquibase(
                    "db/changelog/db.changelog-master.yml",
                    new ClassLoaderResourceAccessor(),
                    jdbcConnection
            );

            liquibase.update();

        } catch (LiquibaseException e) {
            e.printStackTrace();
        }
    }
}