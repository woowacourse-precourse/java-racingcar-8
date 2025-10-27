package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class InputView {
    public static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        return parseNames(input);
    }

    public static int readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String raw = Console.readLine();
        return parseTryCount(raw);
    }

    private static List<String> parseNames(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 비어있습니다.");
        }
        String[] parts = input.split(",");
        List<String> names = new ArrayList<>();
        for (String p : parts) {
            String t = p.trim();
            if (t.isEmpty() || t.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다: " + t);
            }
            names.add(t);
        }
        return names;
    }

    private static int parseTryCount(String input) {
        try {
            int n = Integer.parseInt(input);
            if (n <= 0) throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
