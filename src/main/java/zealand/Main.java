package zealand;

import zealand.cli.GameCli;
import zealand.facade.GameFacade;
import zealand.repository.MissionRepository;
import zealand.repository.PlayerRepository;
import zealand.service.MissionService;
import zealand.service.PlayerService;

public class Main {
    public static void main(String[] args) {
        // Forklar: Hvad er forskellen på en klasse og et objekt?
        PlayerRepository playerRepository = new PlayerRepository();
        MissionRepository missionRepository = new MissionRepository();

        // Forklar: Hvorfor sender vi repositories ind i konstruktørerne?
        PlayerService playerService = new PlayerService(playerRepository);
        MissionService missionService = new MissionService(missionRepository, playerRepository);
        GameFacade game = new GameFacade(playerService, missionService);

        new GameCli(game).run();
    }
}