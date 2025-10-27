package racingcar.support;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public final class NameParser {

    private static final String DELIMITER = ","; // 쉼표 기준

    private NameParser() { }

    /**
     * 입력 문자열을 쉼표 기준으로 분리하고,
     * 각 이름을 트리밍한 뒤 기본 검증(빈 값, 길이 1~5, 중복)을 수행한다.
     * 유효하지 않으면 IllegalArgumentException을 던진다.
     */
    public static List<String> parseNames(String rawLine) {
        if (rawLine == null) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }

        List<String> names = Arrays.stream(rawLine.split(DELIMITER, -1)) // -1: 빈 토큰 유지
                .map(String::trim)
                .collect(Collectors.toList());

        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }

        for (String name : names) {
            validateName(name);
        }

        // 중복 검증
        Set<String> unique = new HashSet<>(names);
        if (unique.size() != names.size()) {
            throw new IllegalArgumentException("자동차 이름에 중복이 있습니다. (입력: " + names + ")");
        }

        return names;
    }

    private static void validateName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름에 빈 값이 포함되어 있습니다.");
        }
        int len = name.length();
        if (len < 1 || len > 5) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하여야 합니다. (입력: " + name + ")");
        }
    }
}
