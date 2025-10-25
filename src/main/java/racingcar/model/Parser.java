package racingcar.model;

import java.util.List;

public class Parser {

    public static final String DELIMITER = ",";

    public static List<String> parse(String input) {

        return List.of(input.split(DELIMITER));

    }
}
