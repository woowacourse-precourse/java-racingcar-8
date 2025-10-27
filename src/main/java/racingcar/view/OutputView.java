package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {

    public static void printStart() {
        System.out.println("실행 결과");
    }

    public static void printRound(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.name() + " : " + car.dash());
        }
        System.out.println();  // 라운드 종료 후 빈 줄 한 줄
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
