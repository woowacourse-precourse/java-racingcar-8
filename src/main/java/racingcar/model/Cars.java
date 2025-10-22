package racingcar.model;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import racingcar.dto.CarDto;

public class Cars implements Iterable<Car> {
    private final List<Car> cars;

    public Cars(List<String> carNames) {
        validateAmount(carNames);

        cars = carNames.stream()
                .map(Car::from)
                .toList();
    }

    private void validateAmount(List<String> carNames) {
        if (carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 목록이 비어 있습니다.");
        }
    }

    public List<CarDto> get() {
        return cars.stream()
                .map(CarDto::from)
                .toList();
    }

    public Stream<Car> stream() {
        return cars.stream();
    }

    @Override
    public Iterator<Car> iterator() {
        return cars.iterator();
    }
}
