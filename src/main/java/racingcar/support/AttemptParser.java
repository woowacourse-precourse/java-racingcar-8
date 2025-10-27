package racingcar.support;

public final class AttemptParser {
    private AttemptParser() {}

    public static int parsePositiveInt(String input) {
        if (input == null) throw new IllegalArgumentException("시도 횟수 입력이 null입니다.");
        String trimmed = input.trim();
        try {
            int n = Integer.parseInt(trimmed);
            if (n <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
            }
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
    }
}
