package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.utils.CarNameValidator;
import racingcar.utils.TryCountValidator;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    private InputView() {}

    public static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        List<String> carNames = Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        CarNameValidator.validate(carNames);

        return carNames;
    }

    public static int readTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();

        TryCountValidator.validate(input);
        return Integer.parseInt(input);
    }
}
