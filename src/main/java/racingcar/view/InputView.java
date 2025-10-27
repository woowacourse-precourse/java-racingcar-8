package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class InputView {
    private static final String CAR_NAME_DELIMITER = ",";

    public static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        List<String> carNames = new ArrayList<>();
        for (String name : input.split(CAR_NAME_DELIMITER)) {
            carNames.add(name.trim());
        }

        return carNames;
    }

    public static String readRoundCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }
}