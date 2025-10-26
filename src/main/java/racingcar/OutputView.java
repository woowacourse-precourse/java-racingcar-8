package racingcar;

public class OutputView {

    public static void currentStatusMessage(Cars cars) {
        for (Car car : cars.getCars()) {
            System.out.println(car.currentStatus());
        }
        System.out.println();
    }
}
