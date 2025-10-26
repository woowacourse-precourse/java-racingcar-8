package racingcar.view.input;

import camp.nextstep.edu.missionutils.Console;
import racingcar.view.exception.EmptyRoundInputException;
import racingcar.view.exception.InvalidRoundNumberInputException;

public class RoundConsoleInputView implements RoundInputView {

    private static final String INPUT_MESSAGE = "시도할 회수는 몇 회인가요?\n";

    @Override
    public int generateRoundNumber() {
        System.out.print(INPUT_MESSAGE);
        String number = Console.readLine();
        validateEmptyString(number);
        validateIsNumber(number);
        return Integer.parseInt(number);
    }

    private void validateIsNumber(String number) {
        for (char ch : number.toCharArray()) {
            if (ch < '0' || ch > '9') {
                throw new InvalidRoundNumberInputException();
            }
        }
    }

    private void validateEmptyString(String number) {
        if (number == null || number.isBlank()) {
            throw new EmptyRoundInputException();
        }
    }
}