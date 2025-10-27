package racingcar.domain;

public class Car {

    private final String name;
    private int position = 0;

    public Car (String name) {
        this.name = name;
        this.position = 0;
    }

    public void move(){
        position++;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public String getProgress(){
        return "-".repeat(position);
    }
}
