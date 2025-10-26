package racingcar;

import racingcar.model.controller.RaceController;
import racingcar.model.raceRule.BasicRaceRule;
import racingcar.model.raceRule.RaceRule;
import racingcar.service.RaceService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        RaceRule raceRule = new BasicRaceRule();
        RaceService raceService = new RaceService(raceRule);

        RaceController raceController = new RaceController(inputView, outputView, raceService);

        raceController.run();
    }
}
