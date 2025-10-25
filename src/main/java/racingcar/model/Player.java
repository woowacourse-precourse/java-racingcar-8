package racingcar.model;

public class Player {

    private final String name;
    private int moved = 0;

    public Player(String name) {
        NameValidator.validateName(name);
        this.name = name;
    }

    public String getName() {return name;}

    public void move() {this.moved++;}

    public int getMoved() {return moved;}
}
