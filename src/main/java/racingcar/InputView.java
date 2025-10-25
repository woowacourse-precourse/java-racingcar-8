package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String MSG_NAMES =
            "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String MSG_TRY_COUNT = "시도할 회수는 몇 회인가요?";

    public String readCarNames() {
        System.out.println(MSG_NAMES);
        String line = Console.readLine();
        Validator.validateRawNames(line);
        return line;
    }

    public int readTryCount() {
        System.out.println(MSG_TRY_COUNT);
        String line = Console.readLine();
        Validator.validateTryCount(line);
        return Integer.parseInt(line);
    }
}
