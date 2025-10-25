package racingcar.view;
import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public String[] readCarNames() {
        System.out.println(MessageConstants.INPUT_CAR_NAMES);
        return Console.readLine().split(",");
    }

    public int readAttemptCount() {
        System.out.println(MessageConstants.INPUT_ATTEMPT_COUNT);
        try {
            return Integer.parseInt(Console.readLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(MessageConstants.ERROR_INVALID_NUMBER);
        }
    }
}
