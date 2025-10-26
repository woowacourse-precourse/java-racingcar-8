package racingcar;

import java.util.List;

public class OutputView {
    public static void printExecutionHeader() {
        System.out.println("실행 결과");
    }

    public static void printRound(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + progressBar(car.getPosition()));
        }
        System.out.println();
    }

    private static String progressBar(int position) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < position; i++) {
            sb.append('-');
        }
        return sb.toString();
    }
}
