package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.view.validator.InputValidator;

public class ConsoleInputView implements InputView {

    private final InputValidator validator;

    public ConsoleInputView(InputValidator validator) {
        this.validator = validator;
    }

    @Override
    public List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        return validator.validateCarNames(input);
    }

    @Override
    public int readTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return validator.validateTryCount(input);
    }
}
