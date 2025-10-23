package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.exception.ExceptionMessage;

public class InputView {

    public String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNames = Console.readLine();
        return validateCarNames(carNames);
    }

    public Integer readAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String attempts = Console.readLine();
        return validateAttempts(attempts);
    }

    public void close() {
        Console.close();
    }

    private String validateCarNames(String carNames) {
        if (carNames.isBlank()) {
            throw new IllegalArgumentException(ExceptionMessage.INPUT_CAR_NAMES_BLANK);
        }
        return carNames;
    }

    private Integer validateAttempts(String attempts) {
        int attemptCount;

        if (attempts.isBlank()) {
            throw new IllegalArgumentException(ExceptionMessage.INPUT_ATTEMPTS_BLANK);
        }

        try {
            attemptCount = Integer.parseInt(attempts);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ExceptionMessage.ATTEMPTS_NOT_INTEGER);
        }

        if (attemptCount <= 0) {
            throw new IllegalArgumentException(ExceptionMessage.ATTEMPTS_NOT_POSITIVE);
        }

        return attemptCount;
    }
}
