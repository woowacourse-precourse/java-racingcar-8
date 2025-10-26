package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.validator.CarNameValidator;
import racingcar.validator.RacingCountValidator;
import java.util.ArrayList;
import java.util.List;

public class InputView {
    private static final String INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String COUNT_INPUT_MESSAGE = "시도할 횟수는 몇 회인가요?";
    private static final String DELIMITER = ",";

    public static List<String> readCarNames() {
        System.out.println(INPUT_MESSAGE);
        String input = Console.readLine();
        return parseCarNames(input);
    }

    private static List<String> parseCarNames(String input) {
        String[] names = input.split(DELIMITER);
        List<String> carNames = new ArrayList<>();

        for (int i = 0; i < names.length; i++) {
            String name = names[i].trim();
            CarNameValidator.validate(name);
            carNames.add(name);
        }

        return carNames;
    }

    public static int readRacingCount() {
        System.out.println(COUNT_INPUT_MESSAGE);
        String input = Console.readLine();
        return RacingCountValidator.parse(input);
    }
}

