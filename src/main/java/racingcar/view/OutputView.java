package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    public OutputView() {
    }

    public void showCurrent(Cars cars) {
        System.out.println("실행 결과");
        cars.printCurrent();
        System.out.println();
    }

    public void showWinners(List<Car> winners) {
        System.out.println("최종 우승자 : " + winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", ")));
    }
}
