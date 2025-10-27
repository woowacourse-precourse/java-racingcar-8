package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class InputView {
    private static final String CAR_NAMES_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String ROUND_COUNT_PROMPT = "시도할 횟수는 몇 회인가요?";
    private static final String DELIMITER = ",";

    public List<String> readCarNames() {
        System.out.println(CAR_NAMES_PROMPT);
        String input = Console.readLine();
        return parseCarNames(input);
    }

    private List<String> parseCarNames(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .toList();
    }

    public int readRoundCount() {
        System.out.println(ROUND_COUNT_PROMPT);
        String input = Console.readLine();
        return parseRoundCount(input);
    }

    private int parseRoundCount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}