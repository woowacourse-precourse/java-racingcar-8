package racingcar.util;

import static racingcar.util.ErrorMessage.*;

public final class RoundsParser {
    private RoundsParser() { }

    // 시도 횟수 입력을 파싱하고 검증하는 메소드 
    public static int parseAndValidate(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException(ROUNDS_NULL);
        }
        // 앞/뒤 공백 허용: (trim 처리)
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(ROUNDS_EMPTY);
        }

        // 정수 형식만 허용
        if (!trimmed.matches("\\d+")) {
            throw new IllegalArgumentException(ROUNDS_FORMAT);
        }

        final int rounds;
        try {
            rounds = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ROUNDS_PARSE_FAIL);
        }
        // 값 1 이상이어야 함
        if (rounds < 1) {
            throw new IllegalArgumentException(ROUNDS_RANGE);
        }

        return rounds;

    }
}
