package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class WinnerResolver {

    public List<String> resolveWinners(Cars cars) {
        List<Car> carList = cars.getCarsView();
        int maxPosition = findMaxPosition(carList);
        return collectNamesAtPosition(carList, maxPosition);
    }

    private int findMaxPosition(List<Car> carList) {
        int max = Integer.MIN_VALUE;
        for (Car car : carList) {
            int position = car.getPosition();
            if (position > max) {
                max = position;
            }
        }
        return max;
    }

    private List<String> collectNamesAtPosition(List<Car> carList, int targetPosition) {
        List<String> winners = new ArrayList<>();
        for (Car car : carList) {
            if (car.getPosition() == targetPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
