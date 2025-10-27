package racingcar.domain;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class NameParser {
    private static final int MAX_NAME_LENGTH = 5;
    private static final Pattern VALID_INPUT_PATTERN =
            Pattern.compile("^[^,]+(,[^,]+)*$");

    private static final Pattern VALID_NAME_PATTERN =
            Pattern.compile("^[a-zA-Z0-9가-힣]{1," + MAX_NAME_LENGTH + "}$");

    public static List<String> parseNames(String input) {
        validateInputFormat(input); // 쉼표 구분 구조 검사
        List<String> names = splitNames(input); // 문자열 분리
        validateNames(names); // 개별 이름, 중복, 길이 검사
        return names;
    }

    private static void validateInputFormat(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }
        if (!VALID_INPUT_PATTERN.matcher(input.trim()).matches()) {
            throw new IllegalArgumentException("자동차 이름은 쉼표(,) 기준으로 구분되어야 하며, 빈 이름은 허용되지 않습니다.");
        }
    }


    private static List<String> splitNames(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();
    }


    private static void validateNames(List<String> names) {
        if (names.stream().distinct().count() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }

        if (names.stream().anyMatch(name -> !VALID_NAME_PATTERN.matcher(name).matches())) {
            throw new IllegalArgumentException("자동차 이름은 한글, 영어, 숫자로 구성된 1~5자의 문자열이어야 합니다.");
        }
    }
}
