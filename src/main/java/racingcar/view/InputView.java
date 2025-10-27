package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import racingcar.util.StringUtils;

public class InputView {
    private static final String INPUT_CAR_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_TRY_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public List<String> inputCarNames() {
        System.out.println(INPUT_CAR_MESSAGE);
        String input = Console.readLine();
            //검증 로직
        return StringUtils.splitByComma(input);
    }


    public static int inputTryNumber() {
        System.out.println(INPUT_TRY_MESSAGE);
        String input = Console.readLine();
        int number = Integer.parseInt(input);
        //검증 로직
        return number;
    }


}
