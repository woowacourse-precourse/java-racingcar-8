package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String CAR_NAME_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRY_COUNT_PROMPT = "시도할 횟수는 몇 회인가요?";
    public static final String CAR_NAME_DELIMITER = ",";

    /**
     * 자동차 이름 입력을 요청하고 문자열을 반환합니다.
     */
    public static String readCarNames() {
        System.out.println(CAR_NAME_PROMPT);
        return Console.readLine();
    }

    /**
     * 시도 횟수 입력을 요청하고 문자열을 반환합니다.
     */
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
        // 1. input이 null 이거나 비어있는지 확인
        // 2. input.chars().allMatch(Character::isDigit) 등을 사용해 숫자인지 확인
        // 3. 숫자가 아니면 예외 발생
    }
}
