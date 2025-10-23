package racingcar.util;

/**
 * 라운드 수 검증용 유틸리티 클래스
 */
public class RoundValidator {

    // 공통 예외 메시지
    private static final String message = "시도할 횟수는 1 이상의 정수여야 합니다.";

    /**
     * 객체 생성 및 상속 방지
     */
    private RoundValidator() {
        throw new AssertionError();
    }

    /**
     * 주어진 라운드 수가 자연수가 아니거나 int형 범위를 넘어가면 IllegalArgumentException 발생
     *
     * @param round
     */
    public static void validate(String round) {
        // null 이거나 공백이면 제외
        if (round == null || round.isBlank()) {
            throw new IllegalArgumentException(message);
        }

        try {
            int value = Integer.parseInt(round);

            // 음수면 제외
            if (value <= 0) {
                throw new IllegalArgumentException(message);
            }
        } catch (NumberFormatException e) {
            // int 형변환이 불가능하면 제외
            throw new IllegalArgumentException(message);
        }
    }
}
