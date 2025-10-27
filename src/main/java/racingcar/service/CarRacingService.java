package racingcar.service;

import racingcar.domain.Car;
import racingcar.domain.Stadium;
import racingcar.service.util.RandomGenerator;
import racingcar.service.util.WinnerPositionCalculator;

import java.util.ArrayList;
import java.util.List;

public class CarRacingService {
    public void init(List<String> cars, int tryCount) {
        Stadium stadium = Stadium.getInstance();
        stadium.setTryCount(tryCount);

        for(String car : cars) {
            stadium.addCar(new Car(car));
        }
    }

    public void start() {
        Stadium stadium = Stadium.getInstance();
        List<Car> cars = stadium.getCars();

        for(int i=0; i<stadium.getTryCount(); i++) {
            for(Car car : cars) {
                car.setStatus(RandomGenerator.generate());
                car.run();
                car.addRecord();
            }
        }
    }

    public List<String> getWinners() {
        Stadium stadium = Stadium.getInstance();
        List<Car> cars = stadium.getCars();

        List<String> winners = new ArrayList<>();
        int winnerPosition = WinnerPositionCalculator.run(cars);

        for(Car car : cars) {
            if(car.getPosition() == winnerPosition) {
                winners.add(car.getCarName());
            }
        }

        return winners;
    }
}
