package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String CAR_NAME_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRY_COUNT_PROMPT = "시도할 횟수는 몇 회인가요?";
    public static final String CAR_NAME_DELIMITER = ",";
    private static final String INVALID_TRY_COUNT_MESSAGE = "시도 횟수는 숫자여야 합니다.";


    public static String readCarNames() {
        System.out.println(CAR_NAME_PROMPT);
        return Console.readLine();
    }

    public static String readTryCount() {
        System.out.println(TRY_COUNT_PROMPT);
        return Console.readLine();
    }

    /**
     * 시도 횟수 입력값이 숫자인지 검증합니다.
     *
     * @param input 사용자의 시도 횟수 입력
     * @throws IllegalArgumentException 유효한 숫자가 아닐 경우
     */
    public static void validateTryCount(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("ERROR: " + INVALID_TRY_COUNT_MESSAGE);
        }

        boolean isNotNumeric = input.chars().anyMatch(c -> !Character.isDigit(c));
        if (isNotNumeric) {
            throw new IllegalArgumentException("ERROR: " + INVALID_TRY_COUNT_MESSAGE);
        }
    }
}
