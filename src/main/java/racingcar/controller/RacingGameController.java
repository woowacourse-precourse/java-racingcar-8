package racingcar.controller;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingGameController {

    public void run() {
        String[] carNames = InputView.inputCarNames();
        List<Car> cars = createCars(carNames);
        int tryCount = Integer.parseInt(InputView.inputPlayCounter());

        System.out.println("\n실행 결과");

        for (int i = 0; i < tryCount; i++) {
            moveAllCars(cars);
            OutputView.printRoundResult(cars);
        }

        printWinners(cars);
    }

    private void moveAllCars(List<Car> cars) {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.move(randomNumber);
        }
    }

    private List<Car> createCars(String[] names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name));
        }
        return cars;
    }

    private void printWinners(List<Car> cars) {
        int maxPosition = cars.stream().mapToInt(Car::getPosition).max().orElse(0);
        List<Car> winners = cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();

        OutputView.printWinners(winners);
    }
}
