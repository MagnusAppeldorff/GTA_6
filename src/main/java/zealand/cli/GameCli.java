package zealand.cli;

import zealand.facade.GameFacade;
import zealand.model.Mission;
import zealand.model.Player;
import java.sql.SQLException;
import java.util.Scanner;

public class GameCli {
    private final GameFacade game;

    public GameCli(GameFacade game) {
        this.game = game;
    }

    public void run() {
        // Forklar: Hvordan virker while og switch? Hvornår stopper løkken?
        try (Scanner input = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\n1. Vis Lucia  2. Vis missioner  3. Gennemfør mission  0. Afslut");
                System.out.print("Vælg: ");
                String choice = input.nextLine();
                try {
                    switch (choice) {
                        case "1" -> showPlayer();
                        case "2" -> showMissions();
                        case "3" -> {
                            System.out.print("Missionens id: ");
                            // Forklar: Hvilken exception kan parseInt kaste?
                            int id = Integer.parseInt(input.nextLine());
                            System.out.println(game.completeMission(id));
                        }
                        case "0" -> running = false;
                        default -> System.out.println("Ukendt valg.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Indtast et helt tal.");
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Kan ikke udføre handlingen: " + e.getMessage());
                } catch (SQLException e) {
                    // Forklar: Hvorfor fanges databasefejl i CLI og ikke med print i Repository?
                    System.out.println("Databasefejl. Tjek forbindelsen til MySQL.");
                    System.out.println("Detaljer: " + e.getMessage());
                }
            }
        }
    }

    private void showPlayer() throws SQLException {
        Player player = game.getPlayer();
        System.out.println(player.getName() + " har " + player.getMoney() + " $");
    }

    private void showMissions() throws SQLException {
        // Forklar: Hvad er en List, og hvad gør en for-each-løkke?
        for (Mission mission : game.getMissions()) {
            System.out.println(mission.getId() + ": " + mission.getTitle() + " [" + mission.getType() + "] - " + mission.getReward() + " $");
        }
    }
}