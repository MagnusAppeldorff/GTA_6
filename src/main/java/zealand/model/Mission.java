package zealand.model;

public class Mission {
    private final int id;
    private final String title;
    private final MissionType type;
    private final int reward;

    public Mission(int id, String title, MissionType type, int reward) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.reward = reward;
    }

    public int getId() {return id;}
    public String getTitle() {return title;}
    public MissionType getType() {return type;}
    public int getReward() {return reward;}
}
