package racingcar;

import java.util.ArrayList;
import java.util.List;

public class InputParser {
    public List<String> parseCarName(String userInput) {
        var result = new ArrayList<String>();

        if (userInput.startsWith(",") || userInput.endsWith(",")) {
            throw new IllegalArgumentException(ErrorMessage.COMMA_IN_WRONG_PLACE);
        }

        String[] parsedInput = userInput.split(",");

        for (String x: parsedInput) {
            if (x.isEmpty())
                throw new IllegalArgumentException(ErrorMessage.COMMAS_IN_A_ROW);
            if (x.isBlank())
                throw new IllegalArgumentException(ErrorMessage.NAME_IS_BLANK);
            if (x.length() > 5)
                throw new IllegalArgumentException(ErrorMessage.NAME_TOO_LONG);
            x = x.strip();
            result.add(x);
        }

        return result;
    }

    public int parseRoundCount(String roundCountInput) {
        return 0;
    }
}
