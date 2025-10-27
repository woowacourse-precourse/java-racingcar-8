package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleInputView implements InputView {
    private static final String PROMPT_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String PROMPT_ROUNDS = "시도할 횟수는 몇 회인가요?";

    @Override
    public String readCarName() {
        System.out.println(PROMPT_NAMES);
        return Console.readLine();
    }

    @Override
    public String readRounds() {
        System.out.println(PROMPT_ROUNDS);
        return Console.readLine();
    }
}
