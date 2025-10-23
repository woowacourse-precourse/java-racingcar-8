package racingcar.validate;

public class NameValidate {
    public static String name(String car) {
        if (car.length() > 5) {
            throw new IllegalArgumentException("자동차의 이름은 5자 이하만 가능합니다.");
        }
        return car;
    }
}
