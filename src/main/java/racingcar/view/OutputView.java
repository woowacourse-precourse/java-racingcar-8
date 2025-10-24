package racingcar.view;

import racingcar.model.Car;
import racingcar.model.Cars;

public class OutputView {
    private static final String POSITION_BAR = "-";

    public void outputRacingResultMessage() {
        System.out.println("실행 결과");
    }

    public void outputRaceRoundResult(final Cars cars) {
        for(Car car : cars.getValue()) {
            System.out.println(car.getName() + " : " + getPositionBar(car));
        }
        System.out.println();
    }

    private String getPositionBar(Car car) {
        StringBuilder result = new StringBuilder();

        for(int i=0; i<car.getPosition(); i++) {
            result.append(POSITION_BAR);
        }

        return result.toString();
    }
}
