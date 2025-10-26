package racingcar.controller;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RacingGameController {
    public static void run() {
        List<Car> cars = readCars();
        int tryCount = InputView.readTryCount();

        System.out.println("\n실행 결과");
        for (int i = 0; i < tryCount; i++) {
            playRound(cars);
            OutputView.printRoundResult(cars);
            System.out.println();
        }

        List<String> winners = findWinners(cars);
        OutputView.printWinners(winners);
    }

    private static List<Car> readCars() {
        List<String> names = InputView.readCarNames();
        Set<String> seen =  new HashSet<String>();
        List<Car> cars = new ArrayList<>();

        for (String name : names) {
            if (!seen.add(name)) {
                throw new IllegalStateException("자동차 이름이 중복됩니다: " + name);
            }
            cars.add(new Car(name));
        }

        return cars;
    }

    private static void playRound(List<Car> cars) {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.move(randomNumber);
        }
    }

    private static List<String> findWinners(List<Car> cars) {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }

        return winners;
    }
}
