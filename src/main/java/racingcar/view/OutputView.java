package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.ArrayList;
import java.util.List;

public class OutputView {
    public void printRound(Cars cars) {
        for (Car c : cars.list()) {
            System.out.println((c.name() + " : " + "-".repeat(c.position())));
        }
        System.out.println();
    }

    public void printWinners(Cars cars) {
        List<Car> carList = cars.list();

        int maxPosition = 0;
        for (Car car : carList) {
            if (car.position() > maxPosition) {
                maxPosition = car.position();
            }
        }

        List<String> winners = new ArrayList<>();

        for (Car car : carList) {
            if (car.position() == maxPosition) {
                winners.add(car.name());
            }
        }

        String result = String.join(", ", winners);

        System.out.println("최종 우승자 : " + result);

    }
}
