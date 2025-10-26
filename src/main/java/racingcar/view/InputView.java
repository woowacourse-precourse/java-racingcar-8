package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    static final String PROMPT_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    static final String PROMPT_TRY_COUNT = "시도할 횟수는 몇 회인가요?";

    public String inputCarName() {
        System.out.println(PROMPT_CAR_NAMES);
        return Console.readLine();
    }

    public String inputTryCount() {
        System.out.println(PROMPT_TRY_COUNT);
        return Console.readLine();
    }

}
