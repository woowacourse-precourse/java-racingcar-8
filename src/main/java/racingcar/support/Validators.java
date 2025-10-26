package racingcar.support;

import racingcar.support.error.BadInputs;
import racingcar.support.error.ErrorCode;

import java.util.*;
import java.util.regex.Pattern;

public class Validators {

    private static final Pattern NAME_PATTERN = Pattern.compile("^\\S{1,5}$");

    public static List<String> parseAndValidateNames(String carNames) {
        checkInputNotNull(carNames);

        List<String> tokens = Arrays.stream(carNames.split(",", -1))
                .map(String::trim)
                .toList();

        if (tokens.isEmpty()) {
            BadInputs.throwError(ErrorCode.EMPTY_INPUT);
        }

        return validateNameDuplication(tokens);

    }

    private static List<String> validateNameDuplication(List<String> tokens) {
        Set<String> names = new LinkedHashSet<>();
        for (String token : tokens) {
            validateNamePattern(token);
            if (!names.add(token)) {
                BadInputs.throwError(ErrorCode.DUPLICATE_NAME);
            }
        }
        return List.copyOf(names);
    }

    private static void validateNamePattern(String t) {
        if (!NAME_PATTERN.matcher(t).matches()) {
            BadInputs.throwError(ErrorCode.INVALID_NAME_RULE);
        }
    }

    public static int validateAttempts(String attempts) {
        checkInputNotNull(attempts);
        String attempt = trimOrFail(attempts);
        return validatePositiveInteger(attempt);
    }

    private static String trimOrFail(String attempts) {
        String attempt = attempts.trim();
        if (attempt.isEmpty()) BadInputs.throwError(ErrorCode.EMPTY_INPUT);
        return attempt;
    }

    private static int validatePositiveInteger(String attempts) {
        try {
            int num = Integer.parseInt(attempts);
            validateAttemptsRange(num);
            return num;
        } catch (NumberFormatException e) {
            BadInputs.throwError(ErrorCode.INVALID_ATTEMPTS_FORMAT);
            return 0;
        }
    }

    private static void validateAttemptsRange(int n) {
        if (n < 1) BadInputs.throwError(ErrorCode.INVALID_ATTEMPTS_RANGE);
    }

    private static void checkInputNotNull(String input) {
        if (input == null) {
            BadInputs.throwError(ErrorCode.NULL_INPUT);
        }
    }

    private static void badInput() {
        throw new IllegalArgumentException("잘못된 입력입니다.");
    }
}
