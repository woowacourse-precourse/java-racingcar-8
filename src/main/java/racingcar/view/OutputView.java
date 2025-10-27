package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

public class OutputView {

    private static final String FINAL_WINNER = "최종 우승자 : ";

    public void currentStatusMessage(Cars cars) {
        for (Car car : cars.getCars()) {
            System.out.println(car.currentStatus());
        }
        System.out.println();
    }

    public void winnerMessage(List<Car> winners) {
        List<String> names = winners.stream()
                .map(Car::displayName)
                .toList();

        System.out.print(FINAL_WINNER);
        System.out.println(String.join(", ", names));
    }
}
