package racingcar.domain;

import java.util.*;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> values;

    private Cars(List<Car> cars) {
        this.values = cars;
    }

    public static Cars fromCommaSeparated(String input) {
        if (input == null) {
            throw new IllegalArgumentException("자동차 이름 입력이 비어 있습니다.");
        }

        // 토큰 파싱 & 공백 제거
        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 필요합니다.");
        }

        // 빈 토큰(공백-only) 금지
        if (names.stream().anyMatch(String::isEmpty)) {
            throw new IllegalArgumentException("자동차 이름에 빈 값이 포함되어 있습니다.");
        }
        //중복 금지
        ensureNoDuplicate(names);

        //Car에서 길이(<=5) 검증 수행
        List<Car> cars = names.stream().map(Car::new).collect(Collectors.toList());
        return new Cars(cars);
    }

    private static void ensureNoDuplicate(List<String> names) {
        Set<String> set = new HashSet<>(names);
        if (set.size() != names.size()) {
            throw new IllegalArgumentException("자동차 이름에 중복이 있습니다.");
        }
    }

    public void moveAll(MoveStrategy strategy) {
        for (Car c : values) {
            c.moveIf(strategy);
        }
    }

    public int maxPosition() {
        return values.stream().mapToInt(Car::getPosition).max().orElse(0);
    }

    public List<String> findWinnerNames() {
        int max = maxPosition();
        return values.stream()
                .filter(c -> c.getPosition() == max)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    public List<Car> getValues() {
        return Collections.unmodifiableList(values);
    }
}