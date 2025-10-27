package racingcar.validator;

public final class NameValidator {

    private NameValidator() {
    }

    public static void validate(String name) {
        String t = name == null ? "" : name.trim();
        if (t.isEmpty() || t.length() > 5) {
            throw new IllegalArgumentException("이름은 1~5자여야 합니다.");
        }
    }

    public static void validateToken(String token) {
        String t = token == null ? "" : token.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
        }
        validate(t);
    }
}


