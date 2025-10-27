package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Winners;

import java.util.List;

public final class OutputView {
    private OutputView() {}

    public static void printHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRound(List<Car> cars) {
        for (Car c : cars) {
            System.out.println(c.name() + " : " + "-".repeat(c.position()));
        }
        System.out.println();
    }

    public static void printWinners(Winners winners) {
        System.out.println("최종 우승자 : " + winners.joinByComma());
    }
}
