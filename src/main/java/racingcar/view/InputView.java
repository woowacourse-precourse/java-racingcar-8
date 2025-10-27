package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.Validator;

import java.util.Arrays;
import java.util.List;

public class InputView {
    private static final String CAR_NAMES_INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String ROUND_COUNT_INPUT_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public List<String> readCarNames() {
        System.out.println(CAR_NAMES_INPUT_MESSAGE);
        String input = Console.readLine();

        List<String> names = Arrays.asList(input.split(","));

        names = Validator.validateCarNames(names);

        return names;
    }

    public int readRoundCount() {
        System.out.println(ROUND_COUNT_INPUT_MESSAGE);
        String input = Console.readLine();

        int roundCount = parseRoundCount(input);

        Validator.validateRoundCount(roundCount);

        return roundCount;
    }

    private static int parseRoundCount(String input) {
        int result;

        try {
            result = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("round count must be a number");
        }

        return result;
    }
}
