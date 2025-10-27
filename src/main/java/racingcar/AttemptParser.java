package racingcar;

public final class AttemptParser {

    private AttemptParser() {}

    public static int parseAttempts(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수를 입력하세요.");
        }
        final String s = raw.trim();
        final int n = parseIntSafe(s);
        if (n <= 0) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 1 이상이어야 합니다.");
        }
        return n;
    }

    private static int parseIntSafe(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 숫자여야 합니다.");
        }
    }
}
