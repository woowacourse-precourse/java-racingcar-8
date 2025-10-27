package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

import static racingcar.enums.ErrorMessage.*;
import static racingcar.enums.InfoMessage.REQUEST_MOVE_NUM;
import static racingcar.enums.InfoMessage.REQUEST_NAME;

public class InputView {

    private final static String DELIMITER = ",";

    public InputView() {
    }

    public List<String> getNames() {
        System.out.println(REQUEST_NAME.getMessage());
        String input = Console.readLine();
        return validateNames(input);
    }

    public List<String> validateNames(String rawInput) {
        List<String> names = Arrays.stream(rawInput.split(DELIMITER))
                .map(String::trim)
                .toList();
        for (String name : names) {
            nameRule(name);
        }
        return names;
    }

    private void nameRule(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(NAME_IS_BLANK.getMessage());
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException(NAME_OVER_FIVE.getMessage());
        }
    }

    public Integer getMoveNum() {
        System.out.println(REQUEST_MOVE_NUM.getMessage());
        String input = Console.readLine();
        return validateMoveNum(input);
    }

    public Integer validateMoveNum(String rawInput) {
        try {
            int num = Integer.parseInt(rawInput);
            if (num < 0) {
                throw new IllegalArgumentException(NUM_NOT_POSITIVE.getMessage());
            }
            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NUM_CONTAINS_CHAR.getMessage());
        }
    }
}
