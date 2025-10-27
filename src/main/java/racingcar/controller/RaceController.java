package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.CarFactory;
import racingcar.service.CarInputValidator;
import racingcar.service.CountInputValidator;
import racingcar.view.RaceInputView;

import java.util.List;

public class RaceController {

    private static List<Car> inputCarData() {
        String carData = RaceInputView.getCars();
        List<String> cars = CarInputValidator.carInputValidator(carData);
        return CarFactory.createCars(cars);
    }

    private static int inputCountData() {
        String countData = RaceInputView.getCount();
        return Integer.parseInt(CountInputValidator.countInputValidator(countData));
    }
}
