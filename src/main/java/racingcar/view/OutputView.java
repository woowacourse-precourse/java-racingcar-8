package racingcar.view;

import racingcar.domain.Cars;

import java.util.List;

public class OutputView {

    private OutputView() {}

    public static void printGameStart() {
        System.out.println("\n실행 결과");
    }

    public static void printRaceResult(Cars cars) {
        cars.getCars().forEach(car -> System.out.println(car.toString()));
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
