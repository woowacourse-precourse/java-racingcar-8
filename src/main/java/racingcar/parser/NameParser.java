package racingcar.parser;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NameParser {

    private final static String DELIMITER = ",";

    private NameParser() {
    }

    public static List<String> parseName(String input) {
        validateInputNotNullOrBlank(input);

        List<String> carNames = splitDelimiter(input);
        validateCarNameDuplicate(carNames);

        return carNames;
    }

    private static void validateInputNotNullOrBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }
    }

    private static void validateCarNameDuplicate(List<String> carNames) {
        Set<String> uniqueNames = new HashSet<>();
        for (String name : carNames) {
            if (uniqueNames.contains(name)) {
                throw new IllegalArgumentException(name);
            }
            uniqueNames.add(name);
        }
    }

    private static List<String> splitDelimiter(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .toList();
    }

}
