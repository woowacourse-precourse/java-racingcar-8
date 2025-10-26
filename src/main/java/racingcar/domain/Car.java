package racingcar.domain;

public class Car {

    private String name;
    private int position;

    public Car(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getMovePosition() {
        return position;
    }

    private void movePosition() {
        this.position += 1;
    }
}
