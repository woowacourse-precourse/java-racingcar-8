package racingcar.infrastructure;

import camp.nextstep.edu.missionutils.Console;
import racingcar.application.InputValidator;
import java.util.Arrays;
import java.util.List;

public class ConsoleInputView {
    public List<String> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        List<String> carNames = Arrays.asList(input.split(","));
        InputValidator.validateCarNames(carNames);
        return carNames;
    }

    public int getAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return InputValidator.parseAttemptCount(input);
    }
}
