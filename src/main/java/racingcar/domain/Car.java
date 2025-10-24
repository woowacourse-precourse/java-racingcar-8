package racingcar.domain;

public class Car {

    private final String name;

    private int moveCount;

    public String getName() {
        return this.name;
    }

    public int getMoveCount() {
        return moveCount;
    }


    public void plusMoveCount() {
        moveCount += 1;
    }


    public Car(String name) {
        this.name = name;
        this.moveCount = 0;
    }

    public static CarDto carDto(Car car) {
        return new CarDto(car.getName(), car.getMoveCount());
    }
}


