package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputView {

    public List<String> readCarNames() {
        String input = Console.readLine();
        checkInputIsNullOrEmpty(input);
        return parseCarNames(input);
    }

    public int readRoundCount() {
        String input = Console.readLine();
        checkInputIsNullOrEmpty(input);
        return parseToInteger(input);
    }

    void checkInputIsNullOrEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("입력값이 null이거나 비어있습니다.");
        }
    }

    List<String> parseCarNames(String input) {
        return Arrays.stream(input.split(",", -1))
                .map(String::trim)
                .toList();
    }

    int parseToInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("입력값은 정수여야 합니다.");
        }
    }
}
