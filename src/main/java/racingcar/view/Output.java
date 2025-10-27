package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class Output {
    public void printMoveStatus(List<Car> cars) {
        for (Car car : cars) {
            String carName = car.getName();
            int position = car.getPosition();

            System.out.print(carName + " : ");
            for (int i = 0; i < position; i++) {
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }
}
