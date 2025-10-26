package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputView {

    public static List<String> inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름 입력이 비어 있습니다.");
        }

        List<String> carNames = Arrays.asList(input.split(","));

        if (carNames.size() < 2) {
            throw new IllegalArgumentException("자동차는 최소 2대 이상이어야 합니다.");
        }

        if (carNames.stream().anyMatch(String::isBlank)) {
            throw new IllegalArgumentException("자동차 이름에 공백 또는 빈 값이 포함되어 있습니다.");
        }

        for (String name : carNames) {
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다: " + name);
            }
        }

        return carNames;
    }

    public static int inputTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("시도 횟수 입력이 비어 있습니다.");
        }

        int tryCount;
        try {
            tryCount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력해야 합니다.");
        }

        if (tryCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }

        return tryCount;
    }
}
