package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Application {
    private static final int MAX_NAME_LENGTH = 5;
    private static final String DELIMITER = ",";

    public static void main(String[] args) {
        List<String> carNames = readCarNames();
        int roundCount = readRoundCount();

        RacingGame game = new RacingGame(carNames, roundCount);
        game.play();
    }

    private static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        return parseAndValidateCarNames(input);
    }

    private static List<String> parseAndValidateCarNames(String input) {
        validateNotEmpty(input, "자동차 이름은 빈 값일 수 없습니다.");

        List<String> names = Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .toList();

        validateCarNames(names);
        return names;
    }

    private static void validateCarNames(List<String> names) {
        for (String name : names) {
            validateNameNotEmpty(name);
            validateNameLength(name);
        }
        validateNoDuplicates(names);
    }

    private static void validateNameNotEmpty(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 값일 수 없습니다.");
        }
    }

    private static void validateNameLength(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }

    private static void validateNoDuplicates(List<String> names) {
        Set<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    private static int readRoundCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return parseAndValidateRoundCount(input);
    }

    private static int parseAndValidateRoundCount(String input) {
        validateNotEmpty(input, "시도 횟수는 빈 값일 수 없습니다.");

        try {
            int roundCount = Integer.parseInt(input);
            validatePositiveNumber(roundCount);
            return roundCount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private static void validatePositiveNumber(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("시도 횟수는 양의 정수여야 합니다.");
        }
    }

    private static void validateNotEmpty(String input, String message) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
    }
}