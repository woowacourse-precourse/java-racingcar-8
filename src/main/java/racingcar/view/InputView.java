package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputView {

    private static final String DELIMITER = ",";
    private static final String READ_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String READ_TRIAL_COUNT_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public List<String> readCarNames() {
        System.out.println(READ_CAR_NAMES_MESSAGE);
        String input = Console.readLine();
        return parseCarNames(input);
    }

    public String readTrialCount() {
        System.out.println(READ_TRIAL_COUNT_MESSAGE);
        return Console.readLine();
    }

    private List<String> parseCarNames(String input) {
        return Arrays.stream(input.split(DELIMITER)).toList();
    }
}
