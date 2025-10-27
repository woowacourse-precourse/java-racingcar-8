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
        int result;
        try{
            result = Integer.parseInt(roundCountInput);
        } catch (Exception e) {
            throw new IllegalArgumentException("시도할 횟수로 정수를 입력해주세요");
        }

        if (result <= 0)
            throw new IllegalArgumentException("시도할 횟수는 양수인 정수만 가능합니다!");

        return result;
    }
}
