package racingcar.service;

import racingcar.domain.Car;
import racingcar.domain.game.RacingCarGame;

import java.util.List;

public class RacingCarService {

    private final RacingCarGame racingCarGame;

    public RacingCarService(RacingCarGame racingCarGame) {
        this.racingCarGame = racingCarGame;
    }

    public void racingGameSet(String readCarName) {
        racingCarGame.createCar(readCarName);
    }

    public List<Car> move() {
        return racingCarGame.randomMove(0, 9);
    }

    public List<Car> getGameResult() {
        return racingCarGame.getWinnerList();
    }
}
