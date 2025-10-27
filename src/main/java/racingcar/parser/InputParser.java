package racingcar.parser;

import racingcar.validator.InputValidate;

import java.util.Arrays;
import java.util.List;

import static racingcar.validator.InputValidate.validateNotBlank;
import static racingcar.validator.InputValidate.validateSeparatorSpacing;

public class InputParser {

    public static List<String> parseInput(String input) {
       // validateNotBlank(input, "자동차 이름 입력");
        validateSeparatorSpacing(input);

        return Arrays.stream(input
                        .trim()
                        .split(","))
                .peek(InputValidate::validateCarNameLength).toList();
    }
}
