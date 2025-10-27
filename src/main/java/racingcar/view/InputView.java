package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import racingcar.dto.CarNames;
import racingcar.exception.ErrorMessage;

public class InputView {

    private static final String CAR_INPUT_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String NUMBER_OF_ATTEMPT_PROMPT = "시도할 횟수는 몇 회인가요?";
    private static final String CAR_NAME_DELIMITER = ",";

    private static final int MIN_ATTEMPT_NUMBER = 0;

    public CarNames readCarNames() {
        System.out.println(CAR_INPUT_PROMPT);
        String input = Console.readLine();

        return parseCarName(input);
    }

    private CarNames parseCarName(String input) {
        validateNotEmpty(input);

        List<String> carNames = Arrays.stream(input.split(CAR_NAME_DELIMITER))
                                  .map(String::trim)
                                  .toList();

        return new CarNames(carNames);
    }

    private static void validateNotEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_CAR_NAME.getMessage());
        }
    }

    public int readNumberOfAttempt() {
        System.out.println(NUMBER_OF_ATTEMPT_PROMPT);
        String input = Console.readLine();

        return parseAttempt(input);
    }

    private int parseAttempt(String input) {
        try {
            int attempt = Integer.parseInt(input);
            validatePositive(attempt);
            return attempt;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                ErrorMessage.INVALID_ATTEMPT_COUNT_FORMAT.getMessage());
        }
    }

    private void validatePositive(int attempt) {
        if (attempt <= MIN_ATTEMPT_NUMBER) {
            throw new IllegalArgumentException(
                ErrorMessage.INVALID_ATTEMPT_COUNT_RANGE.getMessage());
        }
    }
}
