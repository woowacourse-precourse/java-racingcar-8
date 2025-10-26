package racingcar.support;

public final class PositiveIntParser {
    private PositiveIntParser() {}

    public static int parse(String raw) {
        if (raw == null) throw new IllegalArgumentException("시도 횟수 입력이 필요합니다.");
        String s = raw.trim();
        if (s.isEmpty()) throw new IllegalArgumentException("시도 횟수는 비어있을 수 없습니다.");

        try {
            int v = Integer.parseInt(s);
            if (v <= 0) throw new IllegalArgumentException("시도 횟수는 양수여야 합니다.");
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
    }
}
