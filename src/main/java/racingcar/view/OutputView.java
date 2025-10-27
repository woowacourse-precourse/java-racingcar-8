package racingcar.view;

import racingcar.domain.Car;
import java.util.List;

public class OutputView {

    public static void printResultHeader() {
        System.out.println("\n실행 결과");
    }

    // 매 Race 수행마다 Car 결과 출력
    public static void printCars(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car);
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
