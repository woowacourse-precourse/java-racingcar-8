package racingcar.validator;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public class CarNameValidator {
    private static final int MAX_NAME_LENGTH = 5;
    private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Z가-힣]+$");

    public static List<String> parseValidatedNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("잘못된 입력: 자동차 이름을 하나 이상 입력해주세요.");
        }

        String[] splits = input.split(",");
        List<String> names = new ArrayList<>();
        for (String raw : splits) {
            String name = raw.trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("잘못된 입력: 빈 값은 허용되지 않습니다.");
            }
            if (name.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException("잘못된 입력: 이름은 5자 이하만 가능합니다.");
            }
            if (!NAME_PATTERN.matcher(name).matches()) {
                throw new IllegalArgumentException("잘못된 입력: 이름에는 영문 또는 한글만 사용할 수 있습니다.");
            }
            names.add(name);
        }

        Set<String> unique = new HashSet<>(names);
        if (unique.size() != names.size()) {
            throw new IllegalArgumentException("잘못된 입력: 중복된 이름이 있습니다.");
        }

        return names;
    }
}
