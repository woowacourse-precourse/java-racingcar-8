package racingcar.hexagon.domain;

import static java.lang.String.format;

public record Race(Turn turn, Cars cars) {
    private static final int MIN_REQUIRED_CARS = 2;

    public static Race newOf(Turn turn, Cars cars) {
        assertEnough(cars);
        return new Race(turn, cars);
    }

    public Race advance() {
        Turn deducted = turn.deduct();
        Cars driven = cars.drive();
        return new Race(deducted, driven);
    }

    public boolean isAdvanceable() {
        return turn.isLeft();
    }

    public Cars getWinners() {
        return cars.getHasMaxDistance();
    }

    private static void assertEnough(Cars cars) {
        int carCount = cars.size();

        if (carCount < MIN_REQUIRED_CARS) {
            String message = format("적어도 %s 대 이상의 차량이 있어야합니다.", MIN_REQUIRED_CARS);
            throw new IllegalArgumentException(message);
        }
    }
}
