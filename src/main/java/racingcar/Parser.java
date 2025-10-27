package racingcar;

import java.util.List;
import java.util.regex.Pattern;

public class Parser {
    public static List<Car> carNameParser(String input) {
        return Pattern.compile(",")
                .splitAsStream(input)
                .peek(name -> {
                    if (name.length() > 5) {
                        throw new IllegalArgumentException(ErrorMessages.INVALID_NAME_LENGTH.getMessage());
                    }
                    if (name.isBlank()) {
                        throw new IllegalArgumentException(ErrorMessages.INVALID_GENERAL_INPUT.getMessage());
                    }
                })
                .map(name -> new Car(name, 0))
                .toList();
    }

    public static int numberParser(String input) {
        int number = 0;
        try {
            number = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_NUMBER_INPUT.getMessage());
        } catch (Exception e) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_GENERAL_INPUT.getMessage());
        }
        return number;
    }
}
