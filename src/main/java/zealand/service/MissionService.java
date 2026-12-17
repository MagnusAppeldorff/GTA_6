package zealand.service;

import zealand.model.Mission;
import zealand.repository.MissionRepository;
import zealand.repository.PlayerRepository;
import java.sql.SQLException;
import java.util.List;

public class MissionService {
    private final MissionRepository missionRepository;
    private final PlayerRepository playerRepository;

    public MissionService(MissionRepository missionRepository,
                          PlayerRepository playerRepository) {
        this.missionRepository = missionRepository;
        this.playerRepository = playerRepository;
    }

    public List<Mission> getMissions() throws SQLException {
        return missionRepository.findAll();
    }

    public String completeMission(int id) throws SQLException {
        Mission mission = missionRepository.findById(id);
        if (mission == null) {
            throw new IllegalArgumentException("Missionen findes ikke.");
        }
        playerRepository.addMoney(1, mission.getReward());
        return "Gennemført: " + mission.getTitle() + " (+" + mission.getReward() + " $)";
    }
}
