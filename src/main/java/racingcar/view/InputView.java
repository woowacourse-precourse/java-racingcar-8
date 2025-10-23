package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.exception.InvalidAttemptCountException;
import racingcar.exception.NotNumericInputException;

public class InputView {
    public String inputCarNames() {
        return Console.readLine();
    }

    public int inputNumbers() {
        String input = Console.readLine();
        try {
            int number = Integer.parseInt(input);
            if (number <= 0) {
                throw new InvalidAttemptCountException("시도 횟수는 1 이상이어야 합니다.");
            }
            return number;
        } catch (NumberFormatException e) {
            throw new NotNumericInputException("숫자만 입력하세요.");
        }
    }
}
