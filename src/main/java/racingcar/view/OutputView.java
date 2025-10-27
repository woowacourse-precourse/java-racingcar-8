package racingcar.view;

import java.util.List;
import java.util.StringJoiner;
import racingcar.model.Car;

public class OutputView {
    private static final String CAR_NAMES_FORMAT = "%s : %s\n";
    private static final String CAR_NAMES_SEPARATOR = ", ";
    private static final String ONE_STEP = "-";

    public void printResultTitle() {
        print("실행 결과");
    }

    public void printRoundResult(final List<Car> cars) {
        cars.forEach(car ->
            print(CAR_NAMES_FORMAT, car.getName().value(), ONE_STEP.repeat(car.getPosition().value()))
        );
        print("");
    }

    public void printWinners(final List<Car> cars) {
        final StringJoiner stringJoiner = new StringJoiner(CAR_NAMES_SEPARATOR);
        cars.forEach(car -> stringJoiner.add(car.getName().value()));
        print("최종 우승자 : " + stringJoiner);
    }

    private void print(final String message) {
        System.out.println(message);
    }

    private void print(final String format, final Object ... args) {
        System.out.printf(format, args);
    }
}
