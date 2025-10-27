package racingcar.service;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.ArrayList;
import java.util.List;

public class RacingService {
    List<Car> cars = new ArrayList<>();

    public Cars createCars(String[] carNames) {
        for (String carName : carNames) {
            cars.add(new Car(carName.trim()));
        }
        return new Cars(cars);
    }


    public void raceGame(Cars cars) {
        cars.raceAll();
    }

    public List<String> getRaceWinners(Cars cars) {
        return cars.findRaceWinners();
    }
}
