package racingcar.util;

public final class RoundsParser {
    private RoundsParser() { }

    // 시도 횟수 입력을 파싱하고 검증하는 메소드 
    public static int parseAndValidate(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("시도 횟수 입력이 null입니다.");
        }
        // 앞/뒤 공백 허용: (trim 처리)
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수를 입력하세요.");
        }

        // 정수 형식만 허용
        if (!trimmed.matches("\\d+")) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }

        final int rounds;
        try {
            rounds = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수 파싱에 실패했습니다.");
        }
        // 값 1 이상이어야 함
        if (rounds < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }

        return rounds;

    }
}
