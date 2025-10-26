package racingcar.Model;

public class Car {
    private final String name;
    private Integer position;
    private static final Integer MOVE_THRESHOLD = 4;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public Integer getCurrentPosition() {
        return position;
    }

    public void tryMove(Integer randomNumber) {
        if (randomNumber >= MOVE_THRESHOLD) {
            position++;
        }
    }
}
