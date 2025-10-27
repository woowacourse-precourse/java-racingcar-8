package racingcar.domain;


import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class NameParser {
    private static final int MAX_NAME_LANGTH = 5;

    private static final Pattern VALID_INPUT_PATTERN =
            Pattern.compile("^([a-zA-Z0-9가-힣]+)(,[a-zA-Z0-9가-힣]+)*$");

    private static final Pattern VALID_NAME_PATTERN =
            Pattern.compile("^[a-zA-Z0-9가-힣]{1," + MAX_NAME_LANGTH + "}$");


    public static List<String> parseNames(String input) {
        if (!VALID_INPUT_PATTERN.matcher(input.trim()).matches()) {
            throw new IllegalArgumentException("자동차 이름은 쉼표(,) 기준으로 구분되어야 하며, 빈 이름은 허용되지 않습니다.");
        }

        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim).toList();

        if (names.stream().distinct().count() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }

        for (String name : names) {
            if (!VALID_NAME_PATTERN.matcher(name).matches()) {
                throw new IllegalArgumentException("자동차 이름은 한글, 영어, 숫자로 구성된 1~5자의 문자열이어야 합니다.");
            }
        }

        return names;

    }
}
