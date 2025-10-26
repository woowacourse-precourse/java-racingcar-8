package racingcar.view;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class InputView {

    public static String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = readLine();
        validateInput(input);
        return input;
    }

    public static String readGameCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = readLine();
        validateInput(input);
        return input;
    }

    private static void validateInput(String input) {
        validateNullInput(input);
        validateEmptyInput(input);
    }

    private static void validateNullInput(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력은 null 이 될 수 없습니다.");
        }
    }

    private static void validateEmptyInput(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException("입력은 빈 문자열이 될 수 없습니다.");
        }
    }
}
