package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class InputParser {
    private static final int NAME_MAX_LEN = 5;
    private static final String COMMA = ",";

    private InputParser() {
    }

    public static List<String> parseCarNames(final String input) {
        final String trimmed = safeTrim(input);
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 입력이 비어 있습니다");
        }

        final String[] tokens = trimmed.split(Pattern.quote(COMMA), -1);
        final List<String> names = new ArrayList<>();
        for (String token : tokens) {
            final String name = token.trim();
            validateName(name);
            names.add(name);
        }
        return names;
    }

    public static int parseRounds(final String input) {
        final String trimmed = safeTrim(input);
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("시도할 횟수 입력이 비어 있습니다");
        }
        final int rounds;
        try {
            rounds = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수는 1 이상의 정수여야 합니다");
        }
        if (rounds < 1) {
            throw new IllegalArgumentException("시도할 횟수는 1 이상의 정수여야 합니다");
        }
        return rounds;
    }

    private static String safeTrim(final String s) {
        return s == null ? "" : s.trim();
    }

    private static void validateName(final String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다");
        }
        if (name.length() > NAME_MAX_LEN) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하여야 합니다");
        }
    }
}

