package racingcar.util;

import static racingcar.util.ErrorMessage.*;

public final class RoundsParser {
    private RoundsParser() { }

    // 시도 횟수 입력을 파싱하고 검증하는 메소드 
    public static int parseAndValidate(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException(ROUNDS_NULL);
        }
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(ROUNDS_EMPTY);
        }

        if (!trimmed.matches("\\d+")) {
            throw new IllegalArgumentException(ROUNDS_FORMAT);
        }

        final int rounds;
        try {
            rounds = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ROUNDS_PARSE_FAIL);
        }

        if (rounds < 1) {
            throw new IllegalArgumentException(ROUNDS_RANGE);
        }
        return rounds;

    }
}
