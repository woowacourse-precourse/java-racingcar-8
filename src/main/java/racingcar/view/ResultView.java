package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

public class ResultView {

    private ResultView() {}

    public static void printRunHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRound(Cars cars) {
        for (Car car : cars.getValues()) {
            System.out.println(car.getName() + " : " + repeatDash(car.getPosition()));
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        String joined = joinWithComma(winners);
        System.out.println("최종 우승자 : " + joined);
    }

    private static String repeatDash(int count) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < count) {
            sb.append("-");
            i++;
        }
        return sb.toString();
    }

    private static String joinWithComma(List<String> names) {
        StringBuilder sb = new StringBuilder();
        int size = names.size();
        int i = 0;
        for (String name : names) {
            sb.append(name);
            if (i < size - 1) {
                sb.append(", ");
            }
            i++;
        }
        return sb.toString();
    }
}
