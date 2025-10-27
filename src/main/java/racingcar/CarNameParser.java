package racingcar;

import java.util.ArrayList;
import java.util.List;

public class CarNameParser {
    private static final int MAX_NAME_LENGTH = 5;

    public List<String> parse(String input) {
        validateInput(input);
        String[] names = input.split(",");
        return parseNames(names);
    }

    private void validateInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 값일 수 없습니다.");
        }
    }

    private List<String> parseNames(String[] names) {
        List<String> carNames = new ArrayList<>();
        for (String name : names) {
            String trimmedName = name.trim();
            validateCarName(trimmedName);
            carNames.add(trimmedName);
        }
        return carNames;
    }

    private void validateCarName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 값일 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }
}