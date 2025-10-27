package racingcar.io;

import racingcar.domain.model.Car;
import racingcar.domain.model.Race;
import racingcar.util.RaceConstant;

import java.util.List;

public class Output {

    public static void printMessage(String message) {
        System.out.println(message);
    }

    public static void printResult(Race race) {
        race.getCars()
            .forEach(
                car -> System.out.println(car.getName() + " : " + "-".repeat(Math.max(0, car.getPosition())))
            );
        System.out.println();
    }

    public static void printWinners(List<Car> winners) {
        System.out.println(RaceConstant.WINNER_MESSAGE + String.join(
            ", ",
            winners.stream()
                .map(Car::getName)
                .toList()
        ));
    }

}
