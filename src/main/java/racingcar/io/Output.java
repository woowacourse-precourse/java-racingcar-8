package racingcar.io;

import racingcar.domain.model.Race;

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

}
