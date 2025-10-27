package racingcar;

import java.util.List;

public class OutputView {

    public static void printCarStatus(Car car) {
        String position = createPositionMarker(car.getPosition());
        System.out.println(car.getName() + " : " + position);
    }

    private static String createPositionMarker(int position) {
        StringBuilder marker = new StringBuilder();
        for (int i = 0; i < position; i++) {
            marker.append("-");
        }
        return marker.toString();
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            printCarStatus(car);
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}

