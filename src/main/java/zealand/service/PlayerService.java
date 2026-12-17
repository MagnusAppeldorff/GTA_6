package zealand.service;

import zealand.model.Player;
import zealand.repository.PlayerRepository;
import java.sql.SQLException;

public class PlayerService {
    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public Player getPlayer() throws SQLException {
        // Forklar: Hvad er forskellen på en konstant og en variabel?
        final int playerId = 1;
        Player player = playerRepository.findById(playerId);
        if (player == null) {
            throw new IllegalStateException("Lucia findes ikke. Kør database.sql.");
        }
        return player;
    }
}
