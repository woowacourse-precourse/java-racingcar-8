package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputView {
    private static final String CAR_NAME_INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRY_COUNT_INPUT_MESSAGE = "시도할 횟수는 몇 회인가요?";
    private static final String TRY_COUNT_ERROR_MESSAGE = "시도할 횟수는 숫자 형식이어야 합니다.";

    public List<String> inputCarNames() {
        System.out.println(CAR_NAME_INPUT_MESSAGE);
        return Arrays.stream(Console.readLine().split(","))
                .toList();
    }

    public int inputTryCount() {
        System.out.println(TRY_COUNT_INPUT_MESSAGE);
        String count = Console.readLine();
        validateCount(count);
        return Integer.parseInt(count);
    }

    private void validateCount(String s) {
        if (!s.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException(TRY_COUNT_ERROR_MESSAGE);
        }
    }
}
