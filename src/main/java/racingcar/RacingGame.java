package racingcar;

import racingcar.util.CarNameValidator;
import racingcar.util.CarNamesExtractor;
import racingcar.view.InputView;

import java.util.List;

public class RacingGame {
    public void start() {
        String carNames = InputView.getCarNames();
        String attempts = InputView.getAttempts();

        List<String> carNameList = CarNamesExtractor.extractCarNames(carNames);

        carNameList.forEach(CarNameValidator::validate);
    }
}
