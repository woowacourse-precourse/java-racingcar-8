package racingcar.validator;

import static racingcar.exception.RacingcarException.NOT_INTEGER_INPUT;

/**
 * 숫자와 관련된 입력 검증을 담당한다.
 */
public class NumberValidator {
    /**
     * 문자열이 정수로 변환 가능한지 확인한다.
     *
     * @param input 검사할 문자열
     */
    public static void requireNumber(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_INTEGER_INPUT.getMessage());
        }
    }

    /**
     * 값이 기준값보다 큰지 확인한다.
     *
     * @param value        검사할 값
     * @param min          비교할 최소값
     * @param errorMessage 검증 실패 시 사용할 메시지
     */
    public static void requireGreaterThan(int value, int min, String errorMessage) {
        if (value <= min) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    /**
     * 값이 최대값을 초과하지 않는지 확인한다.
     *
     * @param value        검사할 값
     * @param max          허용 최대값
     * @param errorMessage 검증 실패 시 사용할 메시지
     */
    public static void requireNotExceed(int value, int max, String errorMessage) {
        if (value > max) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
