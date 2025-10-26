package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String INPUT_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_ATTEMPTS_MESSAGE = "시도할 횟수는 몇 회인가요?";

    // == 입력 요청 메서드 == //
    public String askForCarNames() {
        printInputCarNamesMessage();
        return readLine();
    }

    public String askForAttempts() {
        printInputAttemptsMessage();
        return readLine();
    }

    // == 메시지 출력 메서드 == //
    private void printInputCarNamesMessage() {
        System.out.println(INPUT_CAR_NAMES_MESSAGE);
    }

    private void printInputAttemptsMessage() {
        System.out.println(INPUT_ATTEMPTS_MESSAGE);
    }

    // == 입력 메서드 == //
    private String readLine() {
        return Console.readLine();
    }
}
