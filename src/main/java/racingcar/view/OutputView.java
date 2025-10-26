package racingcar.view;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.entity.Car;

public class OutputView {
    public void printWinner(List<Car> result) {
        String winners = result.stream()
                .map(Car::name)
                .collect(Collectors.joining(","));
    }

}
