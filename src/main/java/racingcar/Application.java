package racingcar;

import racingcar.controller.RaceGameController;
import racingcar.service.RaceGameService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        RaceGameService raceGameService = new RaceGameService();
        RaceGameController raceGameController = new RaceGameController(inputView, outputView, raceGameService);
        raceGameController.run();
    }
}
