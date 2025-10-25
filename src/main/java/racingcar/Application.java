package racingcar;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        List<String> carNames = inputView.readCarNames();

        List<Car> carList = new ArrayList<>();
        for (String name : carNames) {
            carList.add(new Car(name));
        }

        Cars cars = new Cars(carList);


        int rounds = inputView.readTryCount();

        for (int i = 0; i < rounds; i++) {
            cars.raceOnce();
            outputView.printRound(cars);
        }

        outputView.printWinners(cars);
    }
}
