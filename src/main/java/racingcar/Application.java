package racingcar;

import racingcar.controller.RacingGame;
import racingcar.repository.RacingInfo;
import racingcar.service.RaceStarting;
import racingcar.view.RacingResult;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        RacingInfo racingInfo = RacingInfo.getInstance();
        RaceStarting raceStarting = new RaceStarting(racingInfo);
        RacingResult racingResult = new RacingResult();
        RacingGame game = new RacingGame(raceStarting, racingResult, racingInfo);
        game.run();
    }
}
