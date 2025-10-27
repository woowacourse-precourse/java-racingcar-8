package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {
    public static void printProgress(List<Car> cars) {
        System.out.println("실행 결과");
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + car.getProgress());
        }
        System.out.println("\n");
    }

    public static void printWinner(String winner) {
        System.out.println("최종 우승자 : " +  winner);
    }
}
