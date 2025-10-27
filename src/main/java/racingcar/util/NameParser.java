package racingcar.util;

import java.util.ArrayList;
import java.util.List;

import static racingcar.util.ErrorMessage.*;

public final class NameParser {
    private NameParser() {}

    // 사용자 입력 문자열 검증하고, 자동차 이름 리스트로 반환
    public static List<String> parseAndValidate(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException(INPUT_REQUIRED);
        }
        // 쉼표 외 다른 구분자 썼는지 검사
        Validators.validateNoForeignSeparatorsWhenNoComma(raw);

        // 공백 허용: 앞/뒤 공백 제거
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(INPUT_REQUIRED);
        }

        // 쉼표 기준으로 문자열 쪼갬 (-1: 빈 문자열 포함)
        String[] tokens = trimmed.split(",", -1);
        List<String> names = new ArrayList<>();


        for (String token : tokens) {
            // 빈 이름 유무 검사
            Validators.validateNoEmptyToken(token);
            String name = token.trim();
            // 이름 길이 검사
            Validators.validateNameLength(name);
            // 중복 여부 검사
            if(names.contains(name)) {
                throw new IllegalArgumentException("중복된 이름: " + name);
            }

            names.add(name);
        }
        return names;
    }
}
