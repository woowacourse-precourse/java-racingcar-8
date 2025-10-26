package racingcar.view;

import racingcar.model.Car;
import racingcar.model.Cars;

import java.util.ArrayList;
import java.util.List;

public class OutputView {
    private static final String POSITION_BAR = "-";
    private static final String NAME_SEPARATOR = ", ";

    public void outputRacingResultMessage() {
        System.out.println("실행 결과");
    }

    public void outputRaceRoundResult(final Cars cars) {
        for(Car car : cars.getValue()) {
            System.out.println(car.getName() + " : " + POSITION_BAR.repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void outputWinners(List<Car> winners) {
        List<String> result = new ArrayList<>();
        for(Car car : winners) {
            result.add(car.getName());
        }

        System.out.println("최종 우승자 : " + String.join(NAME_SEPARATOR, result));
    }
}
