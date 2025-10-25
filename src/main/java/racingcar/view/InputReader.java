package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.validator.NumberValidator;

public class InputReader {

    public int getTryNumber() {
        String inputValue = Console.readLine();
        NumberValidator.validateNumber(inputValue);
        return Integer.parseInt(inputValue);
    }

    public String getCarNames() {
        return Console.readLine()
                .trim();
    }

}
