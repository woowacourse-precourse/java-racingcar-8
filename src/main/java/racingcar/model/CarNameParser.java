package racingcar.model;

import java.util.Arrays;
import java.util.List;
import racingcar.util.ExceptionMessages;
import racingcar.util.InputValidator;

public class CarNameParser {

    public List<String> parse(String input) {

        InputValidator.checkNull(input, ExceptionMessages.INPUT_NULL);
        InputValidator.checkEmpty(input, ExceptionMessages.INPUT_EMPTY);
        checkSaparatorIncluded(input);

        List<String> parsedNameList;
        parsedNameList = Arrays.asList(input.split(","));

        return parsedNameList;
    }

    private void checkSaparatorIncluded(String input) {
        if (!input.contains(",")) {
            throw new IllegalArgumentException(ExceptionMessages.ERROR.get()
                    + ExceptionMessages.INPUT_WITHOUT_DELIMITER.get());
        }
    }

}
