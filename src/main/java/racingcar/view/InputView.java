package racingcar.view;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.List;

public class InputView {

    public static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = readLine();
        validateInput(input);

        List<String> names = List.of(input.split(","));
        return names;
    }

    public static int readGameCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = readLine();
        validateInput(input);
        int count = parseGameCount(input);
        validatePositiveNumberCount(count);

        int gameCount = Integer.parseInt(input);
        return gameCount;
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

    private static int parseGameCount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("게임 횟수는 숫자만 가능합니다.");
        }
    }

    private static void validatePositiveNumberCount(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("게임 횟수는 1 이상이어야 합니다.");
        }
    }
}
