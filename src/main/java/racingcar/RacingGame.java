package racingcar;

import racingcar.util.AttemptsConverter;
import racingcar.util.AttemptsValidator;
import racingcar.util.CarNameValidator;
import racingcar.util.CarNamesExtractor;
import racingcar.view.InputView;

import java.util.List;

public class RacingGame {
    public void start() {
        String carNames = InputView.getCarNames();
        String attempts = InputView.getAttempts();

        List<String> carNameList = CarNamesExtractor.extractCarNames(carNames);
        int attemptsInt = AttemptsConverter.toInt(attempts);

        validateCarNames(carNameList);
        validateAttempts(attemptsInt);
    }

    private void validateCarNames(List<String> carNameList) {
        carNameList.forEach(CarNameValidator::validate);
    }

    private void validateAttempts(int attempts) {
        AttemptsValidator.validate(attempts);
    }
}
