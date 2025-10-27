package racingcar.view;

import racingcar.model.Car;

import java.util.List;
import java.util.stream.Stream;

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

    public void printWinners(Stream<Car> winnerCars) {
        String winners = String.join(", ", winnerCars.map(Car::getName).toList());
        System.out.println("최종 우승자 : " + winners);
    }
}
