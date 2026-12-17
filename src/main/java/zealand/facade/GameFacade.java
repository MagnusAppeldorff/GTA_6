package zealand.facade;

import zealand.model.Mission;
import zealand.model.Player;
import zealand.service.MissionService;
import zealand.service.PlayerService;
import java.sql.SQLException;
import java.util.List;

// Forklar: Facade er én enkel indgang til flere services.
public class GameFacade {
    private final PlayerService playerService;
    private final MissionService missionService;

    public GameFacade(PlayerService playerService, MissionService missionService) {
        this.playerService = playerService;
        this.missionService = missionService;
    }

    public Player getPlayer() throws SQLException {
        return playerService.getPlayer();
    }

    public List<Mission> getMissions() throws SQLException {
        return missionService.getMissions();
    }

    public String completeMission(int id) throws SQLException {
        return missionService.completeMission(id);
    }
}
