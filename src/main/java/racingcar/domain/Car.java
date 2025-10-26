package racingcar.domain;

public class Car {

    private String name;
    private int movePosition;

    public Car(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getMovePosition() {
        return movePosition;
    }
}
