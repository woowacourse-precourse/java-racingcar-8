package racingcar.ui;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String CAR_NAME_INPUT_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String ROUND_INPUT_PROMPT = "시도할 횟수는 몇 회인가요?";

    public InputView() {
    }

    public String readCarNames() {
        System.out.println(CAR_NAME_INPUT_PROMPT);
        return Console.readLine();
    }

    public String readTotalRound() {
        System.out.println(ROUND_INPUT_PROMPT);
        return Console.readLine();
    }
}
