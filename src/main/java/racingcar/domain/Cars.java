package racingcar.domain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.util.Validator;

public class Cars {
    private final List<Car> cars;

    public Cars(String carNamesInput) {
        Validator.validateCarNamesInput(carNamesInput); // 쉼표, 중복, 빈값 등 검증
        this.cars = createCarsFromNames(carNamesInput);
    }

    private List<Car> createCarsFromNames(String carNamesInput) {
        return Arrays.stream(carNamesInput.split(","))
                .map(String::trim) // 공백 제거
                .map(Car::new)     // Car 객체 생성 (이때 개별 이름 길이 검증)
                .collect(Collectors.toList());
    }

    // 모든 차를 움직이게 합니다.
    public void moveAll() {
        for (Car car : cars) {
            car.attemptMove();
        }
    }

    // 우승자 이름 목록을 반환합니다.
    public List<String> findWinnerNames() {
        int maxPosition = findMaxPosition();

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    // 최대 이동 거리를 찾습니다.
    private int findMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    // View가 출력할 수 있도록 원본 리스트를 제공합니다.
    public List<Car> getCars() {
        return cars;
    }
}