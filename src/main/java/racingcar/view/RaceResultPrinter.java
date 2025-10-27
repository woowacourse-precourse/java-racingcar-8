package racingcar.view;

import racingcar.domain.Car;
import java.util.List;

public class RaceResultPrinter {

    public void printRoundResult(List<Car> cars) {
        System.out.println();
        cars.forEach(car -> {
            String carName = car.getName();
            int position = car.getPosition();
            String dashes = "-".repeat(position);
            
            System.out.println(carName + " : " + dashes);
        });
    }
}
