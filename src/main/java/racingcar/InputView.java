package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;

public class InputView {
    private static final int MAX_NAME_LENGTH = 5;
    private static final String DELIMITER = ",";

    public static String[] getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        validateCarNamesInput(input);
        return input.split(DELIMITER);
    }

    private static void validateCarNamesInput(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }
        if (input.endsWith(DELIMITER)) {
            throw new IllegalArgumentException("자동차 이름이 유효하지 않습니다.");
        }

        String[] names = input.split(DELIMITER);
        for (String name : names) {
            InputView.validateSingleCarName(name);
        }
    }

    private static void validateSingleCarName(String name) {
        String trimmedName = name.trim();
        if (trimmedName.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }
        if (trimmedName.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }
}
