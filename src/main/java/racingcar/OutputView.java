package racingcar;

import java.util.List;

public class OutputView {
    private static final String RESULT_START_MESSAGE = "\n실행 결과";
    private static final String POSITION_MARK = "-";
    private static final String NAME_SEPARATOR = " : ";

    public void printRacingStart() {
        System.out.println(RESULT_START_MESSAGE);
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            printCarPosition(car);
        }
        System.out.println();
    }

    private void printCarPosition(Car car) {
        String position = POSITION_MARK.repeat(car.getPosition());
        System.out.println(car.getName() + NAME_SEPARATOR + position);
    }
}
