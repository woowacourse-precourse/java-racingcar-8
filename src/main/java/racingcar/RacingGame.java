package racingcar;

import java.util.List;

public class RacingGame {

    private final List<Car> cars;
    private final NumberGenerator generator;
    private final MovementRule rule;

    public RacingGame(List<Car> cars, NumberGenerator generator, MovementRule rule) {
        this.cars = cars;
        this.generator = generator;
        this.rule = rule;
    }

    public void runOneRound() {
        for (Car car : cars) {
            int n = generator.next();
            boolean canMove = rule.canMove(n);
            car.moveIf(canMove);
        }
    }

    public void run(int attempts) {
        for (int i = 0; i < attempts; i++) {
            runOneRound();
        }
    }

    // ✅ 우승자 목록 반환 추가
    public List<String> winners() {
        return Winners.find(cars);
    }
}
