package racingcar;

import java.util.ArrayList;
import java.util.List;
import racingcar.controller.GameController;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.view.InputView;

public class Application {
    public static void main(String[] args) {
        List<String> carNames = InputView.readCarNames();
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(new Car(carName));
        }

        GameController gameController = new GameController(new Cars(cars));
        gameController.run();
    }
}
