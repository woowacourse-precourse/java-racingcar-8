package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputHandler {

    public static List<Car> createCars(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야합니다.");
        }

        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        return names.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public static int parseAttempts(String input) {
        try {
            int count = Integer.parseInt(input);
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("1 이상의 숫자를 입력해주세요.");
        }
    }

}
