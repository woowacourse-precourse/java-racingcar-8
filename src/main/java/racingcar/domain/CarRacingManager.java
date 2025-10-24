package racingcar.domain;

import racingcar.view.OutputView;

import java.util.List;

public class CarRacingManager {

    private final Cars cars;

    public CarRacingManager(List<String> carNames) {
        List<Car> carList = carNames.stream()
                .map(Car::new)
                .toList();
        cars = new Cars(carList);
    }

    public void playRound() {
        cars.playOneRound();
        cars.getCars().forEach(OutputView::printCarStatus);
    }

    public List<String> getWinners() {
        return cars.findWinners();
    }

    public List<Car> getCars() {
        return cars.getCars();
    }

}
