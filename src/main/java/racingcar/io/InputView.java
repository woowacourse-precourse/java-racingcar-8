package racingcar.io;

import static racingcar.constants.ErrorMessage.INVALID_ATTEMPT_COUNT;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputView {
    private static final String INPUT_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_ATTEMPT_COUNT_MESSAGE = "시도할 횟수는 몇 회인가요?";

    private InputView() {
    }

    public static List<String> getCarNames() {
        System.out.println(INPUT_CAR_NAMES_MESSAGE);
        String[] input = Console.readLine().split(",");
        return Arrays.stream(input).toList();
    }

    public static Integer getAttemptCount() {
        System.out.println(INPUT_ATTEMPT_COUNT_MESSAGE);
        String input = Console.readLine();

        return parseAttemptCount(input);
    }

    private static Integer parseAttemptCount(String input) {
        Integer attemptCount;
        try {
            attemptCount = Integer.valueOf(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_ATTEMPT_COUNT.getMessage());
        }

        if (attemptCount < 0) {
            throw new IllegalArgumentException(INVALID_ATTEMPT_COUNT.getMessage());
        }

        return attemptCount;
    }

    public static void closeConsole() {
        Console.close();
    }
}
