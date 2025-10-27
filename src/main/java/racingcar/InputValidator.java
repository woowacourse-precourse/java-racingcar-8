package racingcar;

import java.util.ArrayList;
import java.util.List;

public class InputValidator {
    private static final int MAX_NAME_LENGTH = 5;
    private static final String CAR_NAME_DELIMITER = ",";

    public static List<String> parseCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("입력값이 비어있습니다.");
        }
        
        String[] names = input.split(CAR_NAME_DELIMITER);
        List<String> carNames = new ArrayList<>();
        
        for (String name : names) {
            String trimmedName = name.trim();
            validateCarName(trimmedName);
            carNames.add(trimmedName);
        }
        
        return carNames;
    }

    private static void validateCarName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 문자열일 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 " + MAX_NAME_LENGTH + "자 이하여야 합니다.");
        }
    }

    public static int parseAttemptCount(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("입력값이 비어있습니다.");
        }
        
        int count = parseInteger(input);
        validatePositive(count);
        
        return count;
    }

    private static int parseInteger(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private static void validatePositive(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 양수여야 합니다.");
        }
    }
}

