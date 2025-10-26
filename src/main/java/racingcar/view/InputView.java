package racingcar.view;
import camp.nextstep.edu.missionutils.Console;
import racingcar.util.InputValidator;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    private static final String CAR_NAME_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";

    public static List<String> readCarNames(){
        System.out.println(CAR_NAME_PROMPT);
        String input = Console.readLine();
        InputValidator.validateCarNameInput(input);

        return Arrays.stream(input.split(","))
                .map(String::trim)
                .peek(InputValidator::validateCarNameToken)
                .collect(Collectors.toList());
    }
}
