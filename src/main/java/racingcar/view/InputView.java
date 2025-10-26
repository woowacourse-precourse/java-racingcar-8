package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class InputView {

    private static final String DELIMITER = ",";
    private static final String PROMPT_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String PROMPT_ROUND_COUNT = "시도할 횟수는 몇 회인가요?";

    public List<String> readCarNames() {
        printCarNamesPrompt();
        String input = readLine();
        return splitByComma(input);
    }

    public String readRoundCount() {
        printRoundCountPrompt();
        return readLine();

    }

    private void printCarNamesPrompt() {
        System.out.println(PROMPT_CAR_NAMES);
    }

    private void printRoundCountPrompt() {
        System.out.println(PROMPT_ROUND_COUNT);
    }

    private String readLine() {
        return Console.readLine();
    }

    private List<String> splitByComma(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .toList();
    }
}