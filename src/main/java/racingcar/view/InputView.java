package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.InputCarNameValidator;
import racingcar.util.InputTryCountValidator;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    private static final String CAR_NAME_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRY_COUNT_PROMPT = "시도할 횟수는 몇 회인가요?";

    public static List<String> readCarNames() {
        System.out.println(CAR_NAME_PROMPT);
        String input = Console.readLine();
        InputCarNameValidator.validateCarNameInput(input);

        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .peek(InputCarNameValidator::validateCarNameToken)
                .collect(Collectors.toList());

        InputCarNameValidator.validateDuplicateNames(names);

        return names;
    }

    public static int readTryCount() {
        System.out.println(TRY_COUNT_PROMPT);
        String input = Console.readLine();
        return InputTryCountValidator.validateTryCount(input);
    }
}
