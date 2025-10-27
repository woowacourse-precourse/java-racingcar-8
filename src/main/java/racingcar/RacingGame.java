package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {

    private List<Car> cars = new ArrayList<>();

    public void play() {
        cars = InputView.inputCars();
        int count = InputView.inputTryCount();

        System.out.println("\n실행 결과");
        for (int i = 0; i < count; i++) {
            moveCars();
            OutputView.printRoundResult(cars);
        }

        OutputView.printWinners(findWinners());
    }

    private void moveCars() {
        for (Car car : cars) {
            int randomValue = Randoms.pickNumberInRange(0, 9);
            if (randomValue >= 4) {
                car.move();
            }
        }
    }

    private List<Car> findWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        List<Car> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car);
            }
        }
        return winners;
    }
}
