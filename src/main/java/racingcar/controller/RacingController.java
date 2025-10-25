package racingcar.controller;

import racingcar.validator.Validator;
import racingcar.view.InputView;

import java.util.List;

public class RacingController {

    public void run(){
        String carNamesInput = InputView.getCarNames();
        List<String> carNames = Validator.validateAndParseCarNames(carNamesInput);
        String trialCountInput = InputView.getTrialCount();
        int trialCount = Validator.validateAndParseTryCount(trialCountInput);
    }
}
