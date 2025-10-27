package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("자동차 이름을 입력하세요(쉼표로 구분):");
        String rawNames = Console.readLine();
        String[] names = parseNames(rawNames);
        validateNames(names);

    }

    private static String[] parseNames(String input) {
        if (input == null) return new String[0];
        return java.util.Arrays.stream(input.split(","))
            .map(String::trim)
            .toArray(String[]::new);
    }

    private static void validateNames(String[] names) {
        if (names.length == 0) {
            throw new IllegalArgumentException("자동차 이름은 최소 1개 이상이어야 합니다.");
        }
        for (String n : names) {
            if (n.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
            }
            if (n.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다: " + n);
            }
        }
    }
}
