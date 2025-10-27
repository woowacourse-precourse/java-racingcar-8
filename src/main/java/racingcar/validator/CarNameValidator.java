package racingcar.validator;

import java.util.HashSet;
import java.util.Set;

public class CarNameValidator {
    private static final int MAX_NAME_LENGTH = 5;

    public static void validate(String[] names) {
        if (names == null || names.length == 0) {
            throw new IllegalArgumentException("차 이름을 하나 이상 입력하세요.");
        }

        Set<String> seen = new HashSet<>();
        for (String raw : names) {
            if (raw == null) throw new IllegalArgumentException("이름에 null이 포함되어 있습니다.");
            String name = raw.trim();
            if (name.isEmpty()) throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
            if (name.length() > MAX_NAME_LENGTH) throw new IllegalArgumentException("이름은 최대 5자입니다.");
            if (!seen.add(name)) throw new IllegalArgumentException("이름이 중복되었습니다: " + name);
        }
    }
}
