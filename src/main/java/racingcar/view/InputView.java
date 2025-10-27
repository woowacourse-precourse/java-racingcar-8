package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.util.StringUtils;

public class InputView {

    private static final String INPUT_NAMES_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_TRY_COUNT_PROMPT = "시도할 횟수는 몇 회인가요?";

    public List<String> readCarNames() {
        System.out.println(INPUT_NAMES_PROMPT);
        String line = Console.readLine();
        return StringUtils.splitNames(line);
    }

    public int readTryCount() {
        System.out.println(INPUT_TRY_COUNT_PROMPT);
        String line = Console.readLine();
        return StringUtils.parseRounds(line);
    }
}
