package racingcar.view;

import racingcar.domain.Car;

import java.sql.SQLOutput;
import java.util.List;

public class OutputView {

    // 라운드 수 무관 1번만 출력
    public static void printExecutionResultHeader() {
        System.out.println("\n실행 결과");
    }

    // 각 라운드 결과 출력
    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String positionBar = "-".repeat(car.getPosition());
            System.out.println(car.getName() + " : " + positionBar);
        }
        System.out.println(); // 라운드 간 공백 추가
    }

    // 라운드 종료 후 최종 우승자 출력
    public static void printWinners(List<String> winners) {
        String winnerNames = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winnerNames);
    }
}
