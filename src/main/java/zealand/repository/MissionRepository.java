package zealand.repository;

import zealand.config.DatabaseConnection;
import zealand.model.Mission;
import zealand.model.MissionType;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MissionRepository {
    public List<Mission> findAll() throws SQLException {
        List<Mission> missionList = new ArrayList<>();
        String sql = "SELECT id, title, type, reward FROM missions ORDER BY id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            // Forklar: Hvorfor bruger vi while til at gennemløbe ResultSet?
            while (result.next()) {
                missionList.add(mapMission(result));
            }
        }
        return missionList;
    }

    public Mission findById(int id) throws SQLException {
        String sql = "SELECT id, title, type, reward FROM missions WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return mapMission(result);
                }
            }
        }
        return null;
    }

    private Mission mapMission(ResultSet result) throws SQLException {
        // Undersøg: Hvordan oversætter valueOf en String til en enum?
        MissionType type = MissionType.valueOf(result.getString("type"));
        return new Mission(result.getInt("id"), result.getString("title"), type,
                result.getInt("reward"));
    }
}
