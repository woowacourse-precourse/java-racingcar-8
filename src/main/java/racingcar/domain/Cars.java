package racingcar.domain;

import java.util.Arrays;
import java.util.List;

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
}
