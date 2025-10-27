package racingcar.domain.game;

import racingcar.domain.car.Cars;
import racingcar.domain.move.MovePolicy;

public class RacingGame {
    private final Cars cars;
    private final MovePolicy movePolicy;
    
    public RacingGame(Cars cars, MovePolicy movePolicy) {
        this.cars = cars;
        this.movePolicy = movePolicy;
    }
    
    public Cars getCars() {
        return cars;
    }
    
    public void playRound() {
        cars.moveAll(movePolicy);
    }
}
