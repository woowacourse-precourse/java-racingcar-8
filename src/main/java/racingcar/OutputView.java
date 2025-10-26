package racingcar;

public class OutputView {

    public static void printRoundResult(Cars cars) {
        cars.getCarList().forEach(OutputView::printCarStatus);
        System.out.println();
    }

    private static void printCarStatus(Car car) {
        String positionDash = "-".repeat(car.getPosition());
        System.out.println(car.getName() + " : " + positionDash);
    }
}
