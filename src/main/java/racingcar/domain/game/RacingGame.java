package racingcar.domain.game;

import racingcar.domain.car.Car;
import racingcar.domain.car.Cars;
import racingcar.domain.input.TryCount;
import racingcar.domain.move.MovePolicy;

import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final TryCount tryCount;
    private final MovePolicy movePolicy;
    
    public RacingGame(Cars cars, TryCount tryCount, MovePolicy movePolicy) {
        this.cars = cars;
        this.tryCount = tryCount;
        this.movePolicy = movePolicy;
    }
    
    public void play() {
        int rounds = tryCount.getValue();
        for (int i = 0; i < rounds; i++) {
            cars.moveAll(movePolicy);
        }
    }
    
    public Cars getCars() {
        return cars;
    }
    
    public List<Car> getWinners() {
        return cars.findWinners();
    }
}

