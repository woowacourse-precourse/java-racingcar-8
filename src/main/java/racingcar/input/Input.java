package racingcar.input;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import racingcar.exception.ErrorMessage;

public class Input {

    private static final String INPUT_SEPERATOR = ",";
    private static final String PROMPT_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String PROMPT_ATTEMPT_COUNT = "시도할 횟수는 몇 회인가요?";

    public static List<String> readCarNames() {
        System.out.println(PROMPT_CAR_NAMES);
        return extractCarNames(Console.readLine());
    }

    public static int readAttemptCount() {
        System.out.println(PROMPT_ATTEMPT_COUNT);
        try {
            return Integer.parseInt(Console.readLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

    private static List<String> extractCarNames(String input) {
        return Arrays.stream(input.split(INPUT_SEPERATOR))
                .map(String::trim)
                .toList();
    }
}
