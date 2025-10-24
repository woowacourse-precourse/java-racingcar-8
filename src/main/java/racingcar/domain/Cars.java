package racingcar.domain;

import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(String carNamesInput) {
        List<String> carNames = splitCarNames(carNamesInput);
        validateCarNames(carNames);
        this.cars = createCarsFromNames(carNames);
    }

    /**
     * 입력받은 문자열을 쉼표 기준으로 분리합니다.
     */
    private List<String> splitCarNames(String carNamesInput) {
        // 1. carNamesInput.split(InputView.CAR_NAME_DELIMITER) 사용
        // 2. Arrays.stream() 과 .map(String::trim) .toList() 로 변환
        return List.of(); // 임시 반환
    }

    /**
     * 분리된 자동차 이름 목록의 유효성을 검사합니다. (중복, 빈 이름 등)
     */
    private void validateCarNames(List<String> carNames) {
        // 1. 이름이 비어있는지 (e.g. "pobi,,woni")
        // 2. 이름이 중복되는지 (Set 활용)
        // 3. 유효하지 않으면 IllegalArgumentException 발생
    }

    /**
     * 이름 목록으로 Car 객체 리스트를 생성합니다.
     */
    private List<Car> createCarsFromNames(List<String> carNames) {
        // TODO:
        // 1. carNames.stream().map(Car::new).toList() 사용
        // 2. (Car 생성자에서 이름 길이 5자 초과 검증이 자동으로 일어남)
        return List.of(); // 임시 반환
    }


    /**
     * 모든 자동차를 이동시킵니다.
     */
    public void moveAll() {
        // this.cars.forEach(Car::move) 사용
    }

    /**
     * 우승자 이름 목록을 반환합니다.
     */
    public List<String> findWinners() {
        int maxPosition = findMaxPosition();
        return findWinnersAt(maxPosition);
    }

    /**
     * 현재 자동차들 중 가장 높은 위치 값을 찾습니다.
     */
    private int findMaxPosition() {
        // this.cars.stream().mapToInt(Car::getPosition).max().orElse(0) 사용
        return 0; // 임시 반환
    }

    /**
     * 최대 위치에 도달한 자동차들의 이름 목록을 반환합니다.
     */
    private List<String> findWinnersAt(int maxPosition) {

        return List.of(); // 임시 반환
    }

    // --- Getter 메서드 ---

    public List<Car> getCars() {
        return this.cars; // 방어적 복사(Collections.unmodifiableList)를 고려할 수 있으나, 우선은 그대로 반환
    }
}
