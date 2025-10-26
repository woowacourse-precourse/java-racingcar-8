package racingcar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FinalWinner {

    public List<String> getWinners(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            return Collections.emptyList();
        }

        int maxPosition = findMaxPosition(cars);
        return findWinnersByPosition(cars, maxPosition);
    }


    private int findMaxPosition(List<Car> cars) {
        int maxPosition = 0;

        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);

            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    private List<String> findWinnersByPosition(List<Car> cars, int maxPosition) {
        List<String> winnerNames = new ArrayList<>();

        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);

            if (car.getPosition() == maxPosition) {
                winnerNames.add(car.getName());
            }
        }

        return winnerNames;
    }
}