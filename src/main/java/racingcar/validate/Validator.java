package racingcar.validate;

public class Validator {

    public static void validateCarName(String carName) {
        if (carName.length() > 5 || carName.isEmpty()) {
            throw new IllegalArgumentException("입력값은 빈 문자열이거나 공백일 수 없으며, 5글자를 초과할 수 없습니다.");
        }
    }
}
