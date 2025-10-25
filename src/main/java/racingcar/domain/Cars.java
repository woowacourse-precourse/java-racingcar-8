package racingcar.domain;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.view.InputView;

public class Cars {

    private static final String DUPLICATE_CAR_NAME_MESSAGE = "자동차 이름은 중복될 수 없습니다.";

    private final List<Car> cars;

    public Cars(String carNamesInput) {
        List<String> carNames = splitCarNames(carNamesInput);
        validateCarNames(carNames);
        this.cars = createCarsFromNames(carNames);
    }

    // 입력받은 문자열을 쉼표 기준으로 분리합니다.
    private List<String> splitCarNames(String carNamesInput) {
        return Arrays.stream(carNamesInput.split(InputView.CAR_NAME_DELIMITER))
                .map(String::trim)
                .toList();
    }

    //분리된 자동차 이름 목록의 유효성을 검사합니다. (중복, 빈 이름 등)
    private void validateCarNames(List<String> carNames) {
        Set<String> uniqueNames = new HashSet<>(carNames);

        if (uniqueNames.size() != carNames.size()) {
            throw new IllegalArgumentException(DUPLICATE_CAR_NAME_MESSAGE);
        }
    }

    // 이름 목록으로 Car 객체 리스트를 생성합니다.
    private List<Car> createCarsFromNames(List<String> carNames) {
        return carNames.stream()
                .map(Car::new)
                .toList();
    }

    // 모든 자동차를 이동시킵니다.
    public void moveAll() {
        for (Car car : this.cars) {
            car.move();
        }
    }

    // 우승자 이름 목록을 반환합니다.
    public List<String> findWinners() {
        int maxPosition = findMaxPosition();
        return findWinnersAt(maxPosition);
    }

    //현재 자동차들 중 가장 높은 위치 값을 찾습니다.
    private int findMaxPosition() {
        return this.cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0); // 차가 없는 경우는 없지만, orElse(0)으로 기본값 처리
    }


    // 최대 위치에 도달한 자동차들의 이름 목록을 반환합니다.
    private List<String> findWinnersAt(int maxPosition) {
        return this.cars.stream()
                .filter(car -> car.isAtSamePosition(maxPosition))
                .map(Car::getName)
                .toList();
    }

    // --- Getter 메서드 ---

    public List<Car> getCars() {
        return this.cars; // 방어적 복사(Collections.unmodifiableList)를 고려할 수 있으나, 우선은 그대로 반환
    }
}
