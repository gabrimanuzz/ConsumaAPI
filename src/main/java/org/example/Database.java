package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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

    public Pokemon getPokemon(String idOrName) throws Exception {
        if (!testConnection()) {
            throw new Exception("Errore database");
        }

        String input = idOrName.trim().toLowerCase();
        String query;
        int idCercato = -1;
        boolean cercaPerId = false;

        try {
            idCercato = Integer.parseInt(input);
            cercaPerId = true;
        } catch (NumberFormatException e) {
            cercaPerId = false;
        }

        if (cercaPerId) {
            query = "SELECT id, name, type1, type2 FROM pokemons WHERE id = ?";
        } else {
            query = "SELECT id, name, type1, type2 FROM pokemons WHERE LOWER(name) = ?";
        }

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            if (cercaPerId) {
                statement.setInt(1, idCercato);
            } else {
                statement.setString(1, input);
            }

            ResultSet rs = statement.executeQuery();

            if (!rs.next()) {
                return null;
            }

            int id = rs.getInt("id");
            String name = rs.getString("name");
            String type1 = rs.getString("type1");
            String type2 = rs.getString("type2");

            List<Types> types = new ArrayList<>();
            if (type1 != null && !type1.isEmpty()) {
                types.add(new Types(new Type(type1)));
            }
            if (type2 != null && !type2.isEmpty()) {
                types.add(new Types(new Type(type2)));
            }

            return new Pokemon(id, name, types);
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
