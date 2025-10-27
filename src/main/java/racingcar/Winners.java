package racingcar;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class Winners {

    private Winners() {}

    public static List<String> find(List<Car> cars) {
        // 최대 위치 계산
        int max = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        // 최대 위치와 같은 자동차들의 이름을 순서대로 반환
        List<String> names = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == max) {
                names.add(car.getName());
            }
        }
        return names;
    }
}
