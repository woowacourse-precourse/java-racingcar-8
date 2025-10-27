package racingcar.validator;

import static racingcar.exception.RacingcarException.BLANK_INPUT;

/**
 * 문자열 관련 기본 검증을 담당한다.
 */
public class StringValidator {
    /**
     * 문자열이 비어 있지 않은지 확인한다.
     *
     * @param input 검사할 문자열
     */
    public static void requireNonBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(BLANK_INPUT.getMessage());
        }
    }

    /**
     * 문자열이 비어 있지 않은지 확인하며, 사용자 정의 메시지를 사용한다.
     *
     * @param input        검사할 문자열
     * @param errorMessage 검증 실패 시 사용할 메시지
     */
    public static void requireNonBlank(String input, String errorMessage) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
