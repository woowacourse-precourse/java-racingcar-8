package racingcar.controller;
import racingcar.domain.Car;
import racingcar.view.InputView;

import java.util.ArrayList;
import java.util.List;

public class RacingGameController {

    private List<Car> createCars(String[] names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name));
        }
        return cars;
    }

    public void run() {
        String[] carNames = InputView.inputCarNames();
        List<Car> cars = createCars(carNames);

        int tryCount = Integer.parseInt(InputView.inputPlayCounter());
        System.out.println("\n실행 결과");
    }



}
