package Football.Entity;

public class Player extends Person {
    private String position;

    public Player(String name, int age, int id, String position) {
        super(name, age, id);
        this.position = position;
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    @Override
    public String getInfo() {
        return "ID: " + getId() + " | Name: " + getName() + " | Age: " + getAge() + " | Position: " + position;
    }
}