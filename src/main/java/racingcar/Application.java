package racingcar;

import racingcar.model.Car;
import racingcar.parser.CarNameParser;
import racingcar.view.InputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();

        String carNames = inputView.readCarNames();
        String attempts = inputView.readAttempts();

        List<String> carNameList = CarNameParser.parse(carNames);
        List<Car> carList = carNameList.stream()
                .map(Car::new)
                .toList();

        carList.forEach(car -> System.out.println("car = " + car.getName()));

        System.out.println("attempts = " + attempts);
    }
}
