package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Position;

public final class InputView {
    private InputView() {
    }

    public static String readNames() {
        System.out.println("경주할 자동차 이름을 입력하시오.");
        String line = Console.readLine();
        if (line == null) {
            throw new IllegalArgumentException();
        }
        return line;
    }

    public static int readAttemptCount() {
        System.out.println("시도할 횟수를 입력하시오.");
        String line = Console.readLine();
        if (line == null) {
            throw new IllegalArgumentException();
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException();
        }
        if (!trimmed.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException();
        }
        return Integer.parseInt(trimmed);
    }
}
