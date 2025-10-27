package racingcar.model;

import racingcar.validation.PlayerNameValidator;

public class Player {

    private final String name;
    private int moved;

    public Player(String name, int moved) {
        PlayerNameValidator.validateName(name);
        this.name = name;
        this.moved = moved;
    }

    public String getName() {return name;}

    public void move() {this.moved++;}

    public int getMoved() {return moved;}
}
