package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.exception.InvalidAttemptCountException;
import racingcar.exception.NotNumericInputException;

public class InputView {
    public String inputCarNames() {
        return Console.readLine();
    }

    public int inputAttemptCount() {
        String input = Console.readLine();
        try {
            int number = Integer.parseInt(input);
            if (number <= 0) {
                throw new InvalidAttemptCountException();
            }
            return number;
        } catch (NumberFormatException e) {
            throw new NotNumericInputException();
        }
    }
}
