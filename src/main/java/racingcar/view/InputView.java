package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String INPUT_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_ATTEMPT_COUNT_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public String inputCarNames() {
        System.out.println(INPUT_CAR_NAMES_MESSAGE);
        String input = Console.readLine();

        validateNotBlank(input);
        return input;
    }

    public int inputAttemptCount() {
        System.out.println(INPUT_ATTEMPT_COUNT_MESSAGE);
        String attemptCount = Console.readLine();
        return Integer.parseInt(attemptCount);
    }

    private void validateNotBlank(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("입력값은 공백일 수가 없습니다.");
        }
    }

}
