package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.exception.NotNumericInputException;

public class InputView {
    public String inputCarNames() {
        return Console.readLine();
    }

    public int inputAttemptCount() {
        String input = Console.readLine();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new NotNumericInputException();
        }
    }
}
