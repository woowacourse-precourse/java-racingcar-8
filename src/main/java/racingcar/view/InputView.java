package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputView {
    public static List<String> readCarName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        String input = Console.readLine();
        if (input.isBlank() || input.isEmpty()) {
            throw new IllegalArgumentException("이름을 입력해야 합니다.");
        }
        List<String> names = Arrays.stream(input.split(",")).map(String::trim).toList();
        if (names.isEmpty() || names.stream().anyMatch(String::isBlank)) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        return names;
    }

    public static int readRound() {
        System.out.println("시도할 회수는 몇회인가요?");
        int round = Integer.parseInt(Console.readLine());
        if (round <= 0) {
            throw new IllegalArgumentException("시도 회수는 1이상 이어야 합니다.");
        }
        return round;
    }
}
