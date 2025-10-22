package racingcar.model;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import racingcar.dto.CarDto;

public class Cars implements Iterable<Car> {
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        validateAmount(cars);

        this.cars = cars;
    }

    public static Cars from(List<String> carNames) {
        List<Car> cars = carNames.stream()
                .map(Car::from)
                .toList();

        return new Cars(cars);
    }

    private void validateAmount(List<Car> cars) {
        if (cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 목록이 비어 있습니다.");
        }
    }

    public Stream<Car> stream() {
        return cars.stream();
    }

    @Override
    public Iterator<Car> iterator() {
        return cars.iterator();
    }
}
