package racingcar;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class Winners {
    private Winners() {}

    public static List<String> of(final List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 우승자를 계산할 자동차가 없습니다.");
        }

        int max = cars.stream()
                .max(Comparator.comparingInt(Car::getPosition))
                .map(Car::getPosition)
                .orElse(0);

        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == max) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
