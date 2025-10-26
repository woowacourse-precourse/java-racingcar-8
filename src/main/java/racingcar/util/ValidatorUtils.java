package racingcar.util;

public class ValidatorUtils {
    public static void validateNameLength(String name){
        if(name.length() > 5){
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }
}
