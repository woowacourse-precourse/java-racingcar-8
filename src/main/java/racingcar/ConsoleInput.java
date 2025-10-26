package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleInput {

    public void read() {
        try {
            String input = Console.readLine();
            if (input == null || input.isBlank()) {
                throw new IllegalArgumentException("값이 입력되지 않았습니다.");
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("입력값이 올바르지 않습니다.");
        }
    }
}