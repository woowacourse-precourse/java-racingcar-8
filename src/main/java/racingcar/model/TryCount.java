package racingcar.model;

/**
 * 시행 횟수의 유효성을 검증하는 클래스입니다.
 */
public class TryCount {
    private final int count;

    /**
     * 문자열의 입력이, 숫자로써 유효한지 검증합니다.
     *
     * @param input 사용자 입력 시행 횟수
     * @throws IllegalArgumentException 숫자가 아닌 문자, 0 이하의 시행횟수의 경우 발생합니다.
     */
    public TryCount(String input) {
        validate(input);
        this.count = Integer.parseInt(input);
    }

    public int getCount() {
        return count;
    }

    private void validate(String input) {
        try {
            int number = Integer.parseInt(input);
            if (number <= 0) {
                throw new IllegalArgumentException("1 미만 불가");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 가능");
        }
    }
}
