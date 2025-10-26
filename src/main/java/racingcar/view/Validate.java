package racingcar.view;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validate {

    public static final String CAR_NUMBER_FORMAT = "^[1-9](\\\\d+)*$";
    public static final String CAR_NAME_FORMAT = "^[a-zA-Z]{1,5}(,[a-zA-Z]{1,5}).*$";

    public void carNumber(String str) {
        if (!str.matches(CAR_NUMBER_FORMAT)) {
            throw new IllegalArgumentException("양의 정수를 입력해주세요.");
        }
    }

    /*
    (검증 목록)
    - 자동차 이름이 5자 초과
    - 쉼표(,)가 아닌 다른 기호가 포함됨
    - 쉼표(,)가 2개 이상 연속됨
    - 공백이 포함됨
     */
    public void carNameFormat(String str) {
        Pattern pattern = Pattern.compile(CAR_NAME_FORMAT);
        Matcher matcher = pattern.matcher(str);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("입력 형식에 맞지 않습니다.");
        }
    }

    public void blank(String str) {
        if (str == null || str.isBlank()) {
            throw new IllegalArgumentException("값을 입력해주세요.");
        }
    }

}
