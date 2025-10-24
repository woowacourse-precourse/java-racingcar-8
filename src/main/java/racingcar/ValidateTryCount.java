package racingcar;

public class ValidateTryCount {
    // 추가적인 고민
    // 없음

    public int parse(String count) {
        if (count == null) {
            throw new IllegalArgumentException("시도 횟수 입력이 null 입니다.");
        }

        String s = count.trim();
        if (s.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수가 비어 있습니다.");
        }

        int value;
        try {
            value = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (value <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }

        return value;
    }
}
