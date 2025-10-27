package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingResult {

    public List<String> findWinners(Cars cars) {
        List<Car> carList = cars.getCars();
        int maxPosition = findMaxPosition(carList);
        return getWinnerNames(carList, maxPosition);
    }

    private int findMaxPosition(List<Car> carList) {
        int maxPosition = 0;
        for (Car car : carList) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    private List<String> getWinnerNames(List<Car> carList, int maxPosition) {
        List<String> winners = new ArrayList<>();
        for (Car car : carList) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
