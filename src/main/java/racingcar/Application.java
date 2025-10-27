package racingcar;

import racingcar.dto.RaceCommand;
import racingcar.dto.RaceResult;
import racingcar.service.RaceService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        RaceCommand raceCommand = InputView.inputString();

        RaceService raceService = new RaceService();
        RaceResult raceResult = raceService.race(raceCommand);

        OutputView.printRaceResult(raceResult);
    }
}
