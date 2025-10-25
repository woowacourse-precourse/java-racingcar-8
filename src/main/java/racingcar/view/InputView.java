package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.validate.Validator;

public class InputView {
    private static final String INPUT_CARS_NAME_MESSAGE = "경주할 자동차 이름을 입력하세요. (이름은 쉼표(,)로 구분)";
    private static final String INPUT_ATTEMPT_COUNT_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public static String inputCarNames() {
        System.out.println(INPUT_CARS_NAME_MESSAGE);
        return Console.readLine();
    }

    public static int inputAttemptCount() {
        System.out.println(INPUT_ATTEMPT_COUNT_MESSAGE);
        String inputAttemptCount = Console.readLine();
        Validator.validateAttemptCount(inputAttemptCount);
        return Integer.parseInt(inputAttemptCount);
    }
}
