package racingcar.support;

public final class AttemptsParser {

    private AttemptsParser() { }

    /**
     * 시도 횟수를 자연수(1 이상)로 파싱한다.
     * 숫자가 아니거나 1 미만이면 IllegalArgumentException 발생.
     */
    public static int parseAttempts(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("시도 횟수가 비어 있습니다.");
        }
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수가 비어 있습니다.");
        }

        final int value;
        try {
            value = Integer.parseInt(trimmed); // 형식 검증(정수 여부)
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다. (입력: " + raw + ")", e);
        }

        if (value < 1) { // 범위 검증
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다. (입력: " + value + ")");
        }
        return value;
    }

}
