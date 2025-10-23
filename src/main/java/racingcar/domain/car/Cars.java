package racingcar.domain.car;

import java.util.List;

public class Cars {

    private final List<Car> value;

    public Cars(final List<Car> cars) {
        validateEmpty(cars);
        validateDuplicate(cars);

        this.value = cars;
    }

    public void print() {
        value.forEach(System.out::println);
    }

    private void validateEmpty(final List<Car> cars) {
        if (cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 목록이 빈 값일 수 없습니다.");
        }
    }

    private void validateDuplicate(final List<Car> cars) {
        final int size = cars.size();
        final long distinctCarCount = cars.stream()
                .distinct()
                .count();

        if (size != distinctCarCount) {
            throw new IllegalArgumentException("중복된 자동차 이름이 존재합니다.");
        }
    }

    public List<Car> getValue() {
        return value;
    }
}
