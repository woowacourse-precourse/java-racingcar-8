package racingcar.domain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;

    public Cars(String namesInput) {
        String[] names = splitNames(namesInput);
        validateDuplicateNames(names);

        // 이름 배열을 Car 객체 리스트로 변환하기
        this.cars = Arrays.stream(names)
                .map(String::trim)
                .map(Car::new)
                .toList();
    }

    // 쉼표(,)로 자동차 이름 구분하기
    private String[] splitNames(String namesInput) {
        return namesInput.split(",");
    }

    /**
     * 자동차 이름 중복을 검사
     */
    private void validateDuplicateNames(String[] names) {
        long distinctCount = Arrays.stream(names)
                .map(String::trim)
                .distinct()
                .count();

        if (distinctCount != names.length) {
            throw new IllegalArgumentException("중복된 자동차 이름입니다.");
        }
    }

    public void raceRound() {
        cars.forEach(Car::move);
    }

    /**
     * OutputView에서 결과를 출력하기 위해 Car 리스트로 반환합니다
     */
    public List<Car> getCars() {
        return cars;
    }

    /**
     * 최종 우승자를 찾아서 이름 리스트를 반환합니다
     */
    public List<String> findWinners() {
        // maxPosition 찾기
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        // maxPosition과 동일한 위치를 가진 모든 차의 이름을 리스트로 반환하기 (중복 우승자)
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }
}
