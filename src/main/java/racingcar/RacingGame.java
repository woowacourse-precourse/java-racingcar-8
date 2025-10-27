package racingcar;

import java.util.List;

public final class RacingGame {
    private final List<Car> cars;
    private final MovePolicy movePolicy;
    private final NumberGenerator generator;

    public RacingGame(final List<Car> cars,
                      final MovePolicy movePolicy,
                      final NumberGenerator generator) {
        this.cars = cars;
        this.movePolicy = movePolicy;
        this.generator = generator;
    }

    // 한 라운드 진행
    public void step() {
        for (Car car : cars) {
            int n = generator.next0to9();
            if (movePolicy.canMove(n)) {
                car.moveForward();
            }
        }
    }

    // 지정된 횟수 만큼만 진행
    public void run(final int attempts) {
        for (int i = 0; i < attempts; i++) {
            step();
        }
    }

    public List<Car> getCars() {
        return cars;
    }
}
