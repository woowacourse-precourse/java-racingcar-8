package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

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
            throw new IllegalArgumentException("자동차 이름 입력값이 존재하지 않습니다.");
        }
        return carNames;
    }

    private Integer validateAttempts(String attempts) {
        int attemptCount;

        if (attempts.isBlank()) {
            throw new IllegalArgumentException("시도할 횟수 입력값이 존재하지 않습니다.");
        }

        try {
            attemptCount = Integer.parseInt(attempts);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수가 Integer 타입이어야 합니다.");
        }

        if (attemptCount <= 0) {
            throw new IllegalArgumentException("시도할 횟수는 1 이상이어야 합니다.");
        }

        return attemptCount;
    }
}
