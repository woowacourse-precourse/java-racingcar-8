package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public final class InputView {

    public static final String CAR_NAME_INPUT_REQUEST_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    public static final String ROUND_INPUT_REQUEST_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public String readCarNames() {
        System.out.println(CAR_NAME_INPUT_REQUEST_MESSAGE);
        return Console.readLine();
    }

    public String readNumberOfRounds() {
        System.out.println(ROUND_INPUT_REQUEST_MESSAGE);
        return Console.readLine();
    }
}
