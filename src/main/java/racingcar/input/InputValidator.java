package racingcar.input;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputValidator {
    private static final int MAX_NAME_LENGTH = 5;

    /**
     * 전체 입력을 검증하고 ParsedInput 객체를 반환한다.
     */
    public ParsedInput validate(String carNamesInput, String tryCountInput) {
        List<String> carNames = parseCarNames(carNamesInput);
        int tryCount = parseTryCount(tryCountInput);
        return new ParsedInput(carNames, tryCount);
    }

    /**
     * 자동차 이름 목록을 쉼표로 분리 후 검증한다.
     */
    private List<String> parseCarNames(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }

        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        for (String name : names) {
            validateCarName(name);
        }
        return names;
    }

    private void validateCarName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다. (" + name + ")");
        }
    }

    /**
     * 시도 횟수 입력을 정수로 변환 후 검증한다.
     */
    private int parseTryCount(String input) {
        try {
            int count = Integer.parseInt(input);
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
