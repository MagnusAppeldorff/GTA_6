package zealand.model;

public class Player {
    private final int id;
    private final String name;
    private int money;

    public Player (int id, String name, int money) {
        this.id = id;
        this.name = name;
        this.money = money;
    }

    public int getId() {return id;}
    public String getName() {return name;}
    public int getMoney() {return money;}

    public void addMoney(int amount) {
        if (amount <= 0) {
            throw new IllegalStateException("Beløbet skal være positivt.");
        }
        money += amount;
    }
}
