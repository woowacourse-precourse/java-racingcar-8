package racingcar.presentation.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.utils.StringUtils;

public class InputView {

    private static final String NAME_INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";

    private InputView() {
    }

    public static List<String> readNames() {
        System.out.println(NAME_INPUT_MESSAGE);
        String nameInput = Console.readLine();
        return StringUtils.split(nameInput);
    }
}
