package racingcar.domain;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
//    만들어야할 기능
//    자동차 목록 저장
//    이름 중복 확인
//    전체 이동 수행(따로 이동시키는 로직 호출해서 사용)
//    우승자 계산

    private final List<Car> cars;

    public Cars(List<Car> cars) {
        validateDuplicateNames(cars);
        this.cars = cars;
    }

    private void validateDuplicateNames(List<Car> cars) {
        long distinctCount = cars.stream()
                .map(Car::getName)
                .distinct()
                .count();
        if (distinctCount != cars.size()) {
            throw new IllegalAccessError("자동차 이름이 중복되었습니다.");
        }
    }

//    이동시키는 로직 호출 후 결과 값을 car.move()에 넣어서 실행
    public void moveAll() {

    }

    public List<Car> findWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .collect(Collectors.toList());
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }
}
