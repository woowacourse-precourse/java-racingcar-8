package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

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
}
