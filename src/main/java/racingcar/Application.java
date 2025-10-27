package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("자동차 이름을 입력하세요(쉼표로 구분):");
        String rawNames = Console.readLine();
        String[] names = parseNames(rawNames);
        validateNames(names);

        System.out.println("시도할 횟수는 몇 회인가요?");
        int attempts = parsePositiveInt(Console.readLine());
        if (attempts < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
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

    private static int parsePositiveInt(String text) {
        try {
            int v = Integer.parseInt(text.trim());
            if (v < 1) throw new NumberFormatException();
            return v;
        } catch (Exception e) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 숫자여야 합니다.");
        }
    }
}
