package racingcar.util;

public class InputParser {

    private static final String DELIMITER = ",";



    public static String[] parse(String input) {
        return input.split(DELIMITER);
    }
}
