package racingcar;

import java.util.List;

public class InputValidator {
    private static final int MAX_NAME_LENGTH = 5;
    private static final String DELIMITER = ",";
    
    public static List<String> validateAndParseCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        
        // 쉼표로 구분된 자동차 이름들을 파싱하고 검증
        List<String> carNames = List.of(input.split(DELIMITER));
        validateCarNames(carNames);
        return carNames;
    }
    
    private static void validateCarNames(List<String> carNames) {
        for (String name : carNames) {
            validateSingleCarName(name.trim());
        }
    }
    
    private static void validateSingleCarName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }
    
    public static int validateRaceCount(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수는 비어있을 수 없습니다.");
        }
        
        int raceCount = parseToInteger(input.trim());
        validatePositiveNumber(raceCount);
        return raceCount;
    }
    
    private static int parseToInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
    
    private static void validatePositiveNumber(int number) {
        // Java 21 Switch Expression 활용
        switch (Integer.signum(number)) {
            case -1, 0 -> throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다.");
            case 1 -> { /* 정상적인 양수 */ }
        }
    }
}