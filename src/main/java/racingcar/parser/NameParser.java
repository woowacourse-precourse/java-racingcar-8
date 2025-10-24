package racingcar.parser;

import java.util.ArrayList;
import java.util.List;
import racingcar.validate.NameValidate;

public class NameParser {

    private static final String VALID_PATTERN = "^[a-zA-Z0-9,가-힣]+$";
    private static final String DELIMITER = ",";

    public static List<String> parse(String input) {
        validateCharacters(input);
        List<String> names = new ArrayList<>();
        String[] temp = input.split(DELIMITER, -1);

        for (String name : temp) {
            validateEmptySpace(name);
            names.add(NameValidate.name(name));
        }

        return names;
    }

    private static void validateEmptySpace(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("공백이 포함되었습니다.");
        }
    }

    private static void validateCharacters(String input) {
        if (!input.matches(VALID_PATTERN)) {
            throw new IllegalArgumentException("자동차 이름은 한글, 영어, 숫자, 쉼표(,)만 사용할 수 있습니다.");
        }
    }


}
