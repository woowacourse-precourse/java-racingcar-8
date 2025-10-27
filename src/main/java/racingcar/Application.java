package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("자동차 이름을 입력하세요(쉼표로 구분):");
        String rawNames = Console.readLine();

        String[] names = parseNames(rawNames);
    }

    private static String[] parseNames(String input) {
        if (input == null) return new String[0];
        return java.util.Arrays.stream(input.split(","))
            .map(String::trim)
            .toArray(String[]::new);
    }
}
