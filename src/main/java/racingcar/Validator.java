package racingcar;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {

    public static void isCorrectInput(String cars) {
        final String regex = "([A-Za-z0-9]{1,5},)*[A-Za-z0-9]{1,5}";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(cars);

        if(!matcher.matches() || cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 5글자 이하의 알파벳, 숫자여야만 합니다."
                    + " 각 자동차는 쉼표(,)로 공백없이 구분됩니다.");
        }
    }

    public static void isCorrectTimes(String times) {
        if (times == null || times.isEmpty()) {
            throw new IllegalArgumentException("시도할 횟수가 잘못되었거나 비었습니다.");
        }

        try {
            Integer.parseInt(times);
        }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수는 숫자여야 합니다.");
        }

    }
}
