package racingcar;

import racingcar.controller.RacingGame;
import racingcar.repository.RacingInfo;
import racingcar.service.RaceStarting;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        RacingInfo racingInfo = new RacingInfo();
        RaceStarting raceStarting = new RaceStarting(racingInfo);
        RacingGame game = new RacingGame(raceStarting, racingInfo);
        game.run();
    }
}
