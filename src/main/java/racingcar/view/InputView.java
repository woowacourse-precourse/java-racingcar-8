package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.validator.InputValidator;

import java.util.List;

public class InputView {
    private static final String INPUT_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_ROUNDS_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public static List<String> readCarNames() {
        System.out.println(INPUT_CAR_NAMES_MESSAGE);
        String input = Console.readLine();
        InputValidator.validateCarNames(input);
        return InputValidator.parseToCarNames(input);
    }

    public static int readRounds() {
        System.out.println(INPUT_ROUNDS_MESSAGE);
        String input = Console.readLine();
        InputValidator.validateRounds(input);
        return InputValidator.parseToRounds(input);
    }
}