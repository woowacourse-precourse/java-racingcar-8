package racingcar.game;

import racingcar.domain.Car;

import java.util.List;

public class RacingGame {

    private final int gameRound;

    public RacingGame(int gameTime) {
        this.gameRound = gameTime;
    }

    public void start(List<Car> carList) {
        for(int i = 0; i< this.gameRound; i++){
            carList.forEach(Car::createRandomNumber);
        }
    }
}
