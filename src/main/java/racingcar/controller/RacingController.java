package racingcar.controller;

import racingcar.service.RacingService;
import racingcar.validator.Validator;
import racingcar.view.InputView;

import java.util.List;

public class RacingController {

    private static final RacingService racingService = new RacingService();

    public void run() {
        String carNamesInput = InputView.getCarNames();
        List<String> carNames = Validator.validateAndParseCarNames(carNamesInput);
        String trialCountInput = InputView.getTrialCount();
        int trialCount = Validator.validateAndParseTryCount(trialCountInput);

        racingService.runGame(carNames, trialCount);
    }
}
