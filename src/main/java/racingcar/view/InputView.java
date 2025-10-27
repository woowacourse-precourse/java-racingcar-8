package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.dto.CarNamesRequest;
import racingcar.dto.RoundRequest;

public class InputView {


    public CarNamesRequest requestCarNames() {
        final String input = input("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return CarNamesRequest.of(input);
    }

    public RoundRequest requestRound() {
        final String input = input("시도할 회수는 몇회인가요?");
        return RoundRequest.of(input);
    }

    private String input(final String message) {
        System.out.println(message);
        return Console.readLine().trim();
    }
}
