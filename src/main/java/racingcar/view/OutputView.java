package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class OutputView {

    // 한 라운드가 끝난 직후 상태 출력
    public void printRoundResult(Cars cars) {
        for (String line : formatRoundResult(cars)) {
            System.out.println(line);
        }
        System.out.println();
    }

    // 최종 우승자 출력
    public void printWinners(List<String> winners) {
        System.out.println(formatWinners(winners));
    }

    // 라운드 결과 형식 가공
    public static List<String> formatRoundResult(Cars cars) {
        List<String> lines = new ArrayList<>();
        for (Car car : cars.asList()) {
            String hyphens = "-".repeat(car.getPosition());
            lines.add(car.getName() + " : " + hyphens);
        }
        return lines;
    }

    // 최종 우승자 형식 가공
    public static String formatWinners(List<String> winners) {
        String joinedNames = String.join(", ", winners);
        return "최종 우승자 : " + joinedNames;
    }
}