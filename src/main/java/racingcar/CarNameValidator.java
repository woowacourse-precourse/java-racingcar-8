package racingcar;

public class CarNameValidator {
    public static void validate(String name){

        if (name.contains(" ")) {
            throw new IllegalArgumentException("이름 내 공백이 있습니다.");
        }

        if (name.length() > 5) {
            throw new IllegalArgumentException("이름이 5자 초과입니다.");
        }

        if (!name.matches("^[A-Za-z]+$")) {
            throw new IllegalArgumentException("이름 내 A-Za-z가 아닌 문자가 있습니다.");
        }
    }
}
