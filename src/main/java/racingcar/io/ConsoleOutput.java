package racingcar.io;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Car;

public class ConsoleOutput implements Output {

    @Override
    public void showStart() {
        System.out.println("\n실행 결과");
    }

    @Override
    public void showRound(List<Car> entries) {
        for (Car car : entries) {
            System.out.println(formatCarLine(car));
        }
        System.out.println();
    }

    @Override
    public void showWinners(List<Car> winners) {
        String names = winners.stream()
                .map(Car::name)
                .collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + names);
    }

    private String formatCarLine(Car car) {
        return car.name() + " : " + "-".repeat(car.positionValue());
    }
}