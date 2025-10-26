package racingcar.domain;

import java.util.regex.Pattern;

public class NameValidator {
    private static final Pattern ALLOWED = Pattern.compile("^[가-힣A-Za-z0-9]+$");

    private NameValidator() {}

    public static void validate(String name) {
        if(name == null || name.isEmpty()) {
            throw new IllegalArgumentException("이름은 비어 있을 수 없습니다.");
        }
        if(name.length() > 5) {
            throw new IllegalArgumentException("이름은 5글자 이하여야 합니다: " + name);
        }
        if(!ALLOWED.matcher(name).matches()) {
            throw new IllegalArgumentException("이름에 허용되지 않는 문자가 있습니다" + name);
        }
    }
}
