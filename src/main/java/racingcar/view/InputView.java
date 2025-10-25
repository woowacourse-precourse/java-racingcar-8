package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.text.MessageFormat;
import racingcar.model.Delimiter;
import racingcar.model.RacingRequest;

public class InputView {
    private InputView() {}

    public static RacingRequest getRacingRequest() {
        String carNames = carNames();
        String totalTurn = totalTurn();
        Console.close();
        return new RacingRequest(totalTurn, carNames);
    }

    public static String carNames() {
        String message = MessageFormat.format("경주할 자동차 이름을 입력하세요.(이름은 {0} 기준으로 구분)", Delimiter.TOSTRING_KOR);
        System.out.println(message);
        return Console.readLine();
    }

    public static String totalTurn() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }
}
