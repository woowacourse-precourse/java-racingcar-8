package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.Validator;

import java.util.Arrays;
import java.util.List;

public class InputView {
    public List<String> readCarNames(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        return Arrays.stream(input.split(","))
                .map(String::trim)
                .peek(Validator::validateCarName)
                .toList();
    }

    public int readAttemptCount(){
        System.out.println("시도할 횟수를 입력하세요.");
        String input = Console.readLine();

        try {
            int attemptCount = Integer.parseInt(input);
            Validator.validateAttemptCount(attemptCount);
            return attemptCount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수만 입력할 수 있습니다.");
        }
    }
}
