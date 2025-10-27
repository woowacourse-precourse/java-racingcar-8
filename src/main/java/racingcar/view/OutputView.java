package racingcar.view;

import racingcar.domain.Car;
import racingcar.Constant;

import java.util.List;
import java.util.ArrayList;

public class OutputView {

    private OutputView() {}

    public static void printResultMessage() {
        System.out.println("\n실행 결과");
    }

    public static void printRoundResult(List<Car> cars) {
        cars.forEach(OutputView::printCarStatus);
        System.out.println();
    }

    private static void printCarStatus(Car car) {
        String positionMarker = convertPositionToMarker(car.getPosition());
        System.out.printf("%s : %s\n", car.getName(), positionMarker);
    }

    private static String convertPositionToMarker(int position) {
        return "-".repeat(position);
    }

    public static void printWinners(List<Car> winners) {
        List<String> winnerNames = new ArrayList<>();
        for (Car car : winners) {
            winnerNames.add(car.getName());
        }
        String result = String.join(Constant.NAME_DELIMITER, winnerNames);
        System.out.println("최종 우승자 : " + result);
    }
}
