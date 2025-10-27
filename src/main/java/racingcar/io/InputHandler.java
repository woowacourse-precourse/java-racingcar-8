package racingcar.io;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

/**
 * 사용자 입력을 처리하는 클래스
 * 콘솔에서 자동차 이름과 시도 횟수를 입력받고 검증한다.
 *
 * @author euics
 */
public class InputHandler {
    private static final int MAX_CAR_NAME_LENGTH = 5;
    private static final int MIN_ATTEMPT_COUNT = 1;

    /**
     * 입력값이 null이거나 빈 문자열인지 검증합니다.
     *
     * @param input 검증할 입력값
     * @param errorMessage 에러 메시지
     * @throws IllegalArgumentException 입력값이 null이거나 빈 문자열인 경우
     */
    private static void validateNotEmpty(String input, String errorMessage) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    /**
     * 자동차 이름들을 검증하고 정리된 리스트를 반환합니다.
     *
     * @param carNamesInput 쉼표로 구분된 자동차 이름들 (예: "pobi,woni,jun")
     * @return 검증된 자동차 이름 리스트
     * @throws IllegalArgumentException 입력값이 null이거나 빈 문자열인 경우
     * @throws IllegalArgumentException 자동차 이름이 5자를 초과하는 경우
     */
    public static List<String> inputCarNames(String carNamesInput) {
        validateNotEmpty(carNamesInput, "자동차 이름을 입력해주세요.");

        return Arrays.stream(carNamesInput.split(","))
                .map(String::trim)
                .filter(Predicate.not(String::isEmpty))
                .peek(carName -> {
                    if (carName.length() > MAX_CAR_NAME_LENGTH) {
                        throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
                    }
                })
                .toList();
    }

    /**
     * 시도 횟수를 검증하고 정수값을 반환합니다.
     *
     * @param attemptCountInput 시도 횟수 문자열 (예: "5")
     * @return 검증된 시도 횟수
     * @throws IllegalArgumentException 입력값이 null이거나 빈 문자열인 경우
     * @throws IllegalArgumentException 숫자 형식이 아닌 경우
     * @throws IllegalArgumentException 1 미만의 값인 경우
     */
    public static int inputAttemptCount(String attemptCountInput) {
        validateNotEmpty(attemptCountInput, "시도 횟수를 입력해주세요.");

        try {
            int attemptCount = Integer.parseInt(attemptCountInput.trim());
            if (attemptCount < MIN_ATTEMPT_COUNT) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return attemptCount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
