package racingcar.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputCarNameValidator {

    private static final String NAME_PATTERN = "^[a-zA-Z0-9가-힣]+$";

    public static void validateCarNameInput(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름 입력이 비어있습니다.");
        }

        if (input.endsWith(",")) {
            throw new IllegalArgumentException("입력은 쉼표(,)로 끝날 수 없습니다.");
        }
    }

    public static void validateCarNameToken(String token) {
        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException("비어있는 자동차 이름이 존재합니다.");
        }
        if (token.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1~5자이어야 합니다.");
        }
        if (!token.matches(NAME_PATTERN)) {
            throw new IllegalArgumentException("자동차 이름은 영문, 한글, 숫자만 사용할 수 있습니다.");
        }
    }

    public static void validateDuplicateNames(List<String> names) {
        Set<String> uniqueNames = new HashSet<>();
        for (String name : names) {
            if (!uniqueNames.add(name)) {
                throw new IllegalArgumentException("중복된 자동차 이름이 존재합니다: " + name);
            }
        }
    }
}
