package racingcar.controller;
import racingcar.domain.Car;
import racingcar.view.InputView;

import java.util.ArrayList;
import java.util.List;

public class RacingGameController {

    public static List<Car> getCars() {
        String[] carsNames = InputView.inputCarNames();
        List<Car> cars = new ArrayList<>();
        for(String name : carsNames){
            cars.add(new Car(name));
        }
        return cars;
    }
}
