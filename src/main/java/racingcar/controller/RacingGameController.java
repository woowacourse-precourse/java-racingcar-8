package racingcar.controller;

import racingcar.domain.Car;
import racingcar.view.InputView;

import java.util.List;

public class RacingGameController {

    public void run(){
        List<String> carNames = InputView.readCarNames();
        List<Car> cars = carNames.stream()
                .map(Car::new)
                .toList();

        int tryCount = InputView.readTryCount();

        for(Car car : cars){
            car.move();
            System.out.println(car.getName()+ " : " + car.getDistance());
        }
        System.out.println(tryCount);
    }
}
