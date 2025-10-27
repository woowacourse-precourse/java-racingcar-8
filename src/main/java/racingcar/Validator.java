package racingcar;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

final class Validator {
    private Validator() {}

    public static void validateRawNames(String raw) {
        if (raw == null) throw new IllegalArgumentException();
        String[] tokens = raw.split(",");
        if (tokens.length == 0) throw new IllegalArgumentException();

        Set<String> seen = new HashSet<>();
        for (String t : tokens) {
            String name = t.trim();
            validateSingleName(name);
            // 중복 허용 요구사항은 없지만, 실수 방지를 위해 중복도 체크
            if (!seen.add(name)) throw new IllegalArgumentException();
        }
    }

    private static void validateSingleName(String name) {
        if (name.isEmpty()) throw new IllegalArgumentException();
        if (name.length() > 5) throw new IllegalArgumentException();
        if (name.contains(" ")) throw new IllegalArgumentException();
    }

    public static void validateTryCount(String raw) {
        if (raw == null || raw.isBlank()) throw new IllegalArgumentException();
        if (!raw.chars().allMatch(Character::isDigit)) throw new IllegalArgumentException();
        int n = Integer.parseInt(raw);
        if (n <= 0) throw new IllegalArgumentException();
    }

    public static void validateNamesList(List<String> names) {
        if (names == null || names.isEmpty()) throw new IllegalArgumentException();
        for (String n : names) validateSingleName(n);
    }
}
