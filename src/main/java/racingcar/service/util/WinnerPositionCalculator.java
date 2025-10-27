package racingcar.service.util;

import racingcar.domain.Car;

import java.util.List;

public class WinnerPositionCalculator {
    public static int run(List<Car> cars) {
        int maxPosition = 0;
        for(Car car : cars) {
            if(maxPosition < car.getPosition()) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }
}