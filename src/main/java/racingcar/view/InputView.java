package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputView {

    public static List<String> readNames() {
        return validateNames(parseNames(Console.readLine()));
    }

    public static int readAttempts() {
        return parseAttempts(Console.readLine());
    }

    // 테스트 가능한 순수 파서
    static List<String> parseNames(String line) {
        if (line == null) {
            throw new IllegalArgumentException("이름 입력이 비어 있습니다.");
        }
        return Arrays.stream(line.split(","))
                .map(String::trim)
                .toList();
    }

    static int parseAttempts(String line) {
        if (line == null) {
            throw new IllegalArgumentException("시도 횟수를 입력하세요.");
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수를 입력하세요.");
        }
        try {
            int value = Integer.parseInt(trimmed);
            if (value <= 0) {
                throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private static List<String> validateNames(List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차가 없습니다.");
        }
        for (String name : names) {
            if (name.isEmpty()) {
                throw new IllegalArgumentException("이름이 공백입니다.");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("이름은 5자 이하여야 합니다.");
            }
        }
        return names;
    }
}
