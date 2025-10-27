package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputView {
    public List<String> inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Arrays.stream(Console.readLine().split(","))
                .toList();
    }

    public int inputTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String count = Console.readLine();
        validateCount(count);
        return Integer.parseInt(count);
    }

    private void validateCount(String s) {
        if (!s.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("시도할 횟수는 숫자 형식이어야 합니다.");
        }
    }
}
