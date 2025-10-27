package racingcar;

import java.util.Arrays;
import java.util.List;

public class StringParser {
    private StringParser() {
    }

    public static List<String> parseCarNames(String[] inputs) {
        List<String> names = Arrays.stream(inputs)
                .map(n -> {
                    // 이름 글자수가 5 보다 클 경우 예외처리
                    if (n.length() > 5) {
                        throw new IllegalArgumentException("Name Is Longer Than 5");
                    }
                    return n;
                })
                .filter(n -> !(n.equals(",")))
                .toList();
        checkNamesSize(names);
        return names;
    }

    //  100 이상의 이름 입력시 예외 처리
    private static void checkNamesSize(List<String> names) {
        if (names.size() >= 100) {
            throw new IllegalArgumentException("Too Much Input Names(More Than 100)");
        }
    }

    public static int parseRoundNumber(String rawTimes) {
        try {
            int times = Integer.parseInt(rawTimes);
            checkNegativeNumber(times);
            checkIntegerMaxNumber(times);
            return times;
            // 횟수가 Integer 형식과 범위가 아닌 경우 예외 처리
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid Number");
        }
    }

    // 횟수가 음수일 경우 예외 처리
    private static void checkNegativeNumber(int times) {
        if (times <= 0) {
            throw new IllegalArgumentException("Invalid Number");
        }
    }

    private static void checkIntegerMaxNumber(int times) {
        if (times >= Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Invalid Number");
        }
    }
}
