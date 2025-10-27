package racingcar.external;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String NAME_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRY_COUNT_PROMPT = "시도할 횟수는 몇 회인가요?";
    private static final String ERROR_NOT_POSITIVE = "시도 횟수는 양수여야 합니다.";
    private static final String ERROR_NOT_NUMBER = "시도 횟수는 숫자여야 합니다.";

    public String readNames() {
        System.out.println(NAME_PROMPT);
        return Console.readLine();
    }

    public int readTryCount() {
        System.out.println(TRY_COUNT_PROMPT);
        String line = Console.readLine();
        return parsePositiveInt(line);
    }

    private int parsePositiveInt(String input) {
        try {
            int n = Integer.parseInt(input.trim());
            if (n <= 0) {
                throw new IllegalArgumentException(ERROR_NOT_POSITIVE);
            }
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_NUMBER, e);
        }
    }
}
