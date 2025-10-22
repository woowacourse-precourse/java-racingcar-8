package validator;

public class CarValidator {

    public static void checkNameLength(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException("이름의 최대 길이는 5글자 입니다.");
        }
    }
}
