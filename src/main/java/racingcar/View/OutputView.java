package racingcar.View;

import racingcar.Model.Car;

public class OutputView {
    public static void printMoveStatus(Car car) {
        System.out.println(car.getName() + " : " + "-".repeat(car.getMoveStatus()));
    }
}
