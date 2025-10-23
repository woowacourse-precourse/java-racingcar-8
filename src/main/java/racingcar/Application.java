package racingcar;

import java.util.List;
import racingcar.domain.Car;
import racingcar.utils.CarFactory;
import racingcar.view.InputView;

public class Application {
    public static void main(String[] args) {
        CarFactory carFactory = new CarFactory();
        List<Car> cars = carFactory.generateCars(InputView.inputCarNames());
        for (Car car : cars) {
            System.out.println(car.getCarName());
        }
    }
}
