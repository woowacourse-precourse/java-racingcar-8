package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public void printExecutionHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRound(final Cars cars) {
        for (Car car : cars.asList()) {
            System.out.println(car.name() + " : " + toHyphens(car.position()));
        }
        System.out.println();
    }

    public void printWinners(final List<Car> winners) {
        String names = winners.stream()
                .map(Car::name)
                .collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + names);
    }

    private String toHyphens(final int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append("-");
        }
        return sb.toString();
    }
}
