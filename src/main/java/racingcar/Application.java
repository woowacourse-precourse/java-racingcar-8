package racingcar;

import racingcar.model.Car;
import racingcar.parser.CarNameParser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        String carNames = inputView.readCarNames();
        Integer attempts = inputView.readAttempts();

        List<String> carNameList = CarNameParser.parse(carNames);
        List<Car> carList = carNameList.stream()
                .map(Car::new)
                .toList();

        outputView.showRacingResultTitle();
        for (int i = 0; i < attempts; i++) {
            carList.forEach(Car::forward);
            outputView.showRacingResult(carList);
        }
    }
}
