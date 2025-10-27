package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.dto.RaceCommand;

public class InputView {

    private static final String CAR_NAMES_INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분";
    private static final String TOTAL_ROUND_INPUT_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public static RaceCommand inputString() {
        System.out.println(CAR_NAMES_INPUT_MESSAGE);
        String rawCarNames = Console.readLine();
        System.out.println(TOTAL_ROUND_INPUT_MESSAGE);
        String roundCount = Console.readLine();

        List<String> carNames = List.of(rawCarNames.split(","));
        return new RaceCommand(carNames, parseInt(roundCount));
    }

    private static int parseInt(String roundCount) {
        try {
            return Integer.parseInt(roundCount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자를 입력해주세요");
        }
    }
}
