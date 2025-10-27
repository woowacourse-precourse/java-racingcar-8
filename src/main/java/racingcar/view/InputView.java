package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.support.AttemptParser;
import racingcar.support.NameParser;

public final class InputView {
    private InputView() {}

    public static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        return NameParser.parseCsv(line);
    }

    public static int readAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = Console.readLine();
        return AttemptParser.parsePositiveInt(line);
    }
}
