package racingcar.view;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.model.Car;

public class Output {
    private static final String PROGRESSBAR = "-";

    public void printResultStart() {
        System.out.println("실행 결과");
    }

    public void printRoundResult(Car[] cars) {
        for (Car car : cars) {
            System.out.printf("%s : %s%n", car.getName(), PROGRESSBAR.repeat(car.getPosition()));
        }
        System.out.println();
    }

    public void printWinners(List<Car> winners) {
        String winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + winnerNames);
    }
}
