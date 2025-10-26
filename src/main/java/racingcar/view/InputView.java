package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String CAR_NAME_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRY_COUNT_PROMPT = "시도할 횟수는 몇 회인가요?";
    public static final String CAR_NAME_DELIMITER = ",";
    private static final String INVALID_TRY_COUNT_MESSAGE = "시도 횟수는 숫자여야 합니다.";
    private static final String EMPTY_TRY_COUNT_MESSAGE = "시도 횟수를 입력해야 합니다.";

    public static String readCarNames() {
        System.out.println(CAR_NAME_PROMPT);
        return Console.readLine();
    }

    public static String readTryCount() {
        System.out.println(TRY_COUNT_PROMPT);
        return Console.readLine();
    }

    public static void validateTryCount(String input) {
        validateNotEmpty(input);
        validateNumeric(input);
    }

    private static void validateNotEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_TRY_COUNT_MESSAGE);
        }
    }

    private static void validateNumeric(String input) {
        char[] chars = input.toCharArray();
        for (char c : chars) {
            validateDigit(c);
        }
    }

    // validateNumeric의 loop 본문입니다.
    private static void validateDigit(char c) {
        if (!Character.isDigit(c)) {
            throw new IllegalArgumentException(INVALID_TRY_COUNT_MESSAGE);
        }
    }
}
