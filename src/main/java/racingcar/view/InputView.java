package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.text.MessageFormat;
import racingcar.domain.Delimiter;
import racingcar.controller.dto.RacingRequest;

public class InputView {
    public InputView() {}

    public RacingRequest getRacingRequest() {
        String carNames = carNames();
        String totalTurn = totalTurn();
        Console.close();

        return new RacingRequest(totalTurn, carNames);
    }

    private String carNames() {
        String message = MessageFormat.format("경주할 자동차 이름을 입력하세요.(이름은 {0} 기준으로 구분)", Delimiter.TOSTRING_KOR);
        System.out.println(message);

        return Console.readLine();
    }

    private String totalTurn() {
        System.out.println("시도할 횟수는 몇 회인가요?");

        return Console.readLine();
    }
}
