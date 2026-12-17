package zealand.repository;

import zealand.config.DatabaseConnection;
import zealand.model.Player;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PlayerRepository {
    public Player findById(int id) throws SQLException {
        String sql = "SELECT id, name, money FROM players WHERE id = ?";
        // Forklar: Hvad lukker try-with-resources automatisk?
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return new Player(result.getInt("id"), result.getString("name"),
                            result.getInt("money"));
                }
            }
        }
        return null;
    }

    public void addMoney(int id, int amount) throws SQLException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Beløbet skal være positivt.");
        }
        String sql = "UPDATE players SET money = money + ? WHERE id = ?";
        // Forklar: Hvorfor bruger vi PreparedStatement og ikke SQL med + ?
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, amount);
            statement.setInt(2, id);
            int changedRows = statement.executeUpdate();
            if (changedRows == 0) {
                throw new SQLException("Spilleren findes ikke i databasen.");
            }
        }
    }
}
