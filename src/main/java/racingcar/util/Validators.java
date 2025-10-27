package racingcar.util;

import java.util.List;

public class Validators {

    public static void validateName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("자동차 이름은 null일 수 없습니다.");
        }
        String t = name.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (t.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다: " + t);
        }
    }

    public static void validateNamesList(List<String> names) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 목록이 비어 있습니다.");
        }
        for (String n : names) {
            validateName(n);
        }
    }

    public static int parsePositiveInt(String s) {
        if (s == null) {
            throw new IllegalArgumentException("시도 횟수 입력이 비어 있습니다.");
        }
        String t = s.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수 입력이 비어 있습니다.");
        }
        int v;
        try {
            v = Integer.parseInt(t);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
        if (v < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return v;
    }
}
