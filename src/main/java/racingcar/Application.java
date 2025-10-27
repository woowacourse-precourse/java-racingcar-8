package racingcar;

import racingcar.model.Cars;
import racingcar.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {

        List<String> carNames = InputView.readCarNames();

        Cars cars = new Cars(carNames);

        int tryCount = InputView.readTryCount();
    }
}
