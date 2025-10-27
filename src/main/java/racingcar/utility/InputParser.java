package racingcar.utility;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class InputParser {
    public static List<String> parseNames(String rawInput) {
        if (rawInput == null) {
            throw new IllegalArgumentException("입력이 null일 수 없습니다.");
        }

        List<String> names = new ArrayList<>();
        Arrays.stream(rawInput.split(",", -1))
                .map(String::trim)
                .forEach(name -> {
                    validateName(name);
                    names.add(name);
                });

        if (names.isEmpty()) {
            throw new IllegalArgumentException("최소 1대 이상의 자동차 이름이 필요합니다.");
        }

        return names;
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }

        if (name.length() < 1 || name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다: " + name);
        }
    }

    public static int parseMoveCount(String rawInput) {
        if (rawInput == null) {
            throw new IllegalArgumentException("시도 횟수 입력이 null일 수 없습니다.");
        }

        String trimmed = rawInput.trim();

        try {
            int count = Integer.parseInt(trimmed);
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

}
