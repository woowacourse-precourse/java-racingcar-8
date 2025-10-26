package racingcar.hexagon.domain;

public class Race {
    private static final int REQUIRED_MIN_CARS = 2;

    private final Cars cars;
    private Turn turn;

    private Race(Turn turn, Cars cars) {
        this.turn = turn;
        this.cars = cars;
    }

    public static Race newOf(Turn turn, Cars cars) {
        assertEnough(cars);
        assertLeft(turn);
        return new Race(turn, cars);
    }

    public void advance() {
        turn = turn.deduct();
        cars.drive();
    }

    public boolean isAdvanceable() {
        return turn.isLeft();
    }

    public Turn getTurn() {
        return turn;
    }

    public Race copy() {
        return new Race(turn, cars.copy());
    }

    public Cars getCars() {
        return cars.copy();
    }

    private static void assertLeft(Turn turn) {
        if (!turn.isLeft()) {
            throw new IllegalArgumentException("남아있는 차수가 없습니다");
        }
    }

    private static void assertEnough(Cars cars) {
        int carCount = cars.size();

        if (carCount < REQUIRED_MIN_CARS) {
            String message = String.format("적어도 %s 대 이상의 차량이 있어야합니다.", REQUIRED_MIN_CARS);
            throw new IllegalArgumentException(message);
        }
    }
}
