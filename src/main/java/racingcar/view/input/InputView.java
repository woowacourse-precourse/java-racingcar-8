package racingcar.view.input;

import camp.nextstep.edu.missionutils.Console;
import racingcar.view.input.dto.InputResult;

public class InputView {
    private final static String INPUT_CAR_NAME_MASSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private final static String INPUT_ATTEMPT_MASSAGE = "시도할 회수는 몇 회 인가요?";

    public InputResult readInput() {
        String carNames = readCarNames();
        String tryCountStr = readTryCount();

        return InputValidator.validateAll(carNames, tryCountStr);
    }

    private String readCarNames() {
        System.out.println(INPUT_CAR_NAME_MASSAGE);
        return Console.readLine();
    }

    private String readTryCount() {
        System.out.println(INPUT_ATTEMPT_MASSAGE);
        return Console.readLine();
    }
}