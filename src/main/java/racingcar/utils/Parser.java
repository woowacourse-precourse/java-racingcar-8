package racingcar.utils;

public class Parser {

    private Parser () {}

    public static String[] parseCarNames(String carInput) {
        if (carInput == null || carInput.isEmpty()) {
            throw new IllegalArgumentException();
        }

        return carInput.split(",");
    }
}
