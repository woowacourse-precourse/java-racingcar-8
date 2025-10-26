package racingcar;

import java.util.List;

public class Car {
    private final String name;
    private int distance;

    public Car(String name) {
        this.name = name;
        this.distance = 0;
    }

    public void move(int randomInt) {
        if (isMove(randomInt)) {
            distance += 1;
        }
    }

    private boolean isMove(int randomInt) {
        return randomInt >= 4;
    }

    public void showDistances() {
        System.out.println(this.name + " : " + "-".repeat(this.distance));
    }

    public int getDistance() {
        return distance;
    }

    public String getName() {
        return name;
    }

    public static List<Car> generateCars(List<String> carNames) {
        return carNames.stream().map(Car::new).toList();
    }
}
