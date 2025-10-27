package racingcar.game;

import racingcar.domain.Car;
import java.util.List;

public class RaceRound {

    public void execute(List<Car> cars) {
        cars.forEach(this::processCarMovement);
    }

    private void processCarMovement(Car car) {
        int randomValue = RandomValueGenerator.generate();
        boolean shouldMove = MovementDeterminer.shouldMove(randomValue);
        
        executeMovement(car, shouldMove);
    }

    private void executeMovement(Car car, boolean shouldMove) {
        if (shouldMove) {
            car.move();
        } else {
            car.stay();
        }
    }
}