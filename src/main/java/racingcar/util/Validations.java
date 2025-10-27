package racingcar.util;

import java.util.List;
import java.util.Objects;

public final class Validations {

    private Validations() {
    }

    public static void validateNames(List<String> names) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 비어있습니다.");
        }
        // 중복 검사용(트리밍 후 동일 이름 금지) — 기본: 대소문자 구분
        var seen = new java.util.LinkedHashSet<String>();

        for (String raw : names) {
            validateSingleName(raw);             // null/blank/6자 이상 방지
            String normalized = raw.trim();
            if (!seen.add(normalized)) {         // 이미 존재하면 false
                throw new IllegalArgumentException("중복된 자동차 이름이 있습니다: " + normalized);
            }
        }
    }

    public static void validateSingleName(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("자동차 이름은 null일 수 없습니다.");
        }

        String name = raw.trim(); // 트리밍 후 검증

        if (name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1~5자여야 합니다: " + name);
        }
    }

    public static void validateAttempts(int attempts) {
        if (attempts <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
