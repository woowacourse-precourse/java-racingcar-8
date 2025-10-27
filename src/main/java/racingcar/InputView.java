package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String INPUT_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_TRY_COUNT_MESSAGE = "시도할 횟수는 몇 회인가요?";

    private String readInput(String promptString) {
        System.out.println(promptString);
        return Console.readLine();
    }

    public String readCarNames() {
        return readInput(INPUT_CAR_NAMES_MESSAGE);
    }

    public String readTryCount() {
        String input = readInput(INPUT_TRY_COUNT_MESSAGE);
        System.out.println();
        return input;
    }
}
