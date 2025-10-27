package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.util.StringUtils;
import racingcar.util.ValidateUtils;

public class InputView {
    private static final String INPUT_CAR_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_TRY_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public List<String> inputCarNames() {
        System.out.println(INPUT_CAR_MESSAGE);
        String input = Console.readLine();
        List<String> carNames = StringUtils.splitByComma(input);
        ValidateUtils.validateCarNames(carNames);
        return carNames;
    }


    public int inputTryNumber() {
        System.out.println(INPUT_TRY_MESSAGE);
        String input = Console.readLine();
        int number = Integer.parseInt(input);
        ValidateUtils.validateTryNumber(number);
        return number;
    }


}
