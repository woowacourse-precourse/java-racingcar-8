package racingcar.service;

public class CountInputValidator {

    public static String countInputValidator(String count) {
        count = count.trim(); // 입력값 앞뒤 공백 제거
        String regex = "^[0-9]+$";
        if (!count.matches(regex)) {
            throw new IllegalArgumentException("숫자만 입력 가능합니다.");
        }
        return count;
    }
}
