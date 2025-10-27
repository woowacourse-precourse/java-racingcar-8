package racingcar.io;

import racingcar.domain.model.Car;
import racingcar.domain.model.Race;
import racingcar.util.RaceConstant;

import java.util.List;

/**
 * 출력을 담당하는 클래스.
 */
public class Output {
    /**
     * 메시지를 출력한다.
     *
     * @param message 출력할 메시지
     */
    public static void printMessage(String message) {
        System.out.println(message);
    }

    /**
     * 경주 결과를 출력한다.
     *
     * @param race 경주 객체
     */
    public static void printResult(Race race) {
        race.getCars()
            .forEach(
                car -> System.out.println(car.getName() + " : " + "-".repeat(Math.max(0, car.getPosition())))
            );
        System.out.println();
    }

    /**
     * 우승자 목록을 출력한다.
     *
     * @param winners 우승자 목록
     */
    public static void printWinners(List<Car> winners) {
        System.out.println(RaceConstant.WINNER_MESSAGE + String.join(
            ", ",
            winners.stream()
                .map(Car::getName)
                .toList()
        ));
    }
}
