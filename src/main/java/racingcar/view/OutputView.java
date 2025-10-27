package racingcar.view;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.entity.Car;
import racingcar.entity.Cars;

public class OutputView {
    public void printWinner(List<Car> result) {
        String winners = result.stream()
                .map(Car::name)
                .collect(Collectors.joining(","));
        System.out.println("최종 우승자 : " + winners);
    }

    public void printPosition(Cars cars) {
        System.out.println(cars.toString());
    }

}
