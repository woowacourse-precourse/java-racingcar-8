package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

/**
 * 콘솔을 통해 사용자의 입력을 받는 기능을 제공하는 클래스입니다.
 */
public class InputView {
    private final String INPUT_PROMPT_FOR_CAR_NAMES = "경주할 자동차 이름을 입력하세요."
            + "(이름은 쉼표(,) 기준으로 구분)";
    private final String INPUT_PROMPT_FOR_ATTEMPTS = "시도할 횟수는 몇 회인가요?";

    /**
     * 사용자에게 자동차의 이름을 입력받습니다.
     *
     * @return 사용자가 입력한 쉼표로 구분된 자동차 이름 문자열
     */
    public String readCarNames() {
        System.out.println(INPUT_PROMPT_FOR_CAR_NAMES);
        return Console.readLine();
    }

    /**
     * 사용자에게 시행 횟수를 입력받습니다.
     *
     * @return 사용자가 입력한 시행 횟수의 문자열
     */
    public String readAttempts() {
        System.out.println(INPUT_PROMPT_FOR_ATTEMPTS);
        return Console.readLine();
    }
}