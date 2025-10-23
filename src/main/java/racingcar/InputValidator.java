package racingcar;

import java.util.List;

public class InputValidator {

    //input 예외 던지는 메서드
    public static void IsNullOrBlank(String str) {
        if (str == null || str.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    public static int parseIterationCount(String countInput) {
        if (countInput == null || countInput.isBlank()) {
            throw new IllegalArgumentException();
        }
        //숫자인지 체크하는 메서드
        if (!countInput.matches("\\d+")) {
            throw new IllegalArgumentException();
        }

        int iterationCount = Integer.parseInt(countInput);
        if (iterationCount < 1) {
            throw new IllegalArgumentException();
        }
        return iterationCount;
    }



    public static void upperThanLimit(List<String> stringList, int limit) {
        boolean result = false;

        for (String str : stringList) {
            if (str.length() > limit) {
                result = true;
                break;
            }
        }

        if (result) {
            throw new IllegalArgumentException();
        }
    }
}
