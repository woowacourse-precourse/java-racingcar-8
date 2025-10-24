package racingcar.parser;

import racingcar.validate.NumberValidate;

public class NumberParser {
    private NumberParser() {}

    public static int parse(String input) {
        return NumberValidate.count(input);
    }
}
