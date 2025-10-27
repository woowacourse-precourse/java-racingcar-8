package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Validator;

import java.util.Arrays;
import java.util.List;

public class InputView {
    public List<String> readCarNames(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        List<String> carNames = Arrays.stream(input.split(","))
                .map(String::trim)
                .toList();

        validateNotEmpty(carNames);

        return carNames;
    }

    private void validateNotEmpty(List<String> carNames) {
        if (carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요.");
        }

        if (carNames.stream().allMatch(String::isEmpty)) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요.");
        }
    }

    public int readAttemptCount(){
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수만 입력할 수 있습니다.");
        }
    }
}
