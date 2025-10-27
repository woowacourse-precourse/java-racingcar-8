package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.Validations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    public static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        List<String> names = Arrays.stream(line.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
        Validations.validateNames(names);
        return names;
    }

    public static int readAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = Console.readLine();
        String trimmed = line.trim();
        int attempts = parsePositiveInt(trimmed);
        Validations.validateAttempts(attempts);
        return attempts;
    }

    private static int parsePositiveInt(String text) {
        if (!text.matches("\\d+")) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력할 수 있습니다.");
        }
        return Integer.parseInt(text);
    }
}
