package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Database {

    //jdbc:sqlite:identifier.sqlite

    private Connection connection = null;
    static Database instance = null;

    private Database() throws SQLException {
        connection = DriverManager.getConnection("jdbc:sqlite:identifier.sqlite");
    }

    public static Database getInstance() throws SQLException {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void insertPokemon(Pokemon p) throws Exception {

        if (!testConnection())
            throw new Exception("Errore database");

        String query = "INSERT INTO pokemons (id, name, type1, type2) VALUES (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(query)) {

            String type1 = p.types().get(0).type().name();
            String type2 = p.types().size() > 1 ? p.types().get(1).type().name() : null;

            statement.setInt(1, p.id());
            statement.setString(2, p.name());
            statement.setString(3, type1);
            statement.setString(4, type2);

            statement.execute();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private boolean testConnection() {
        try {
            return connection.isValid(5);
        } catch (SQLException e) {
            return false;
        }
    }


}
