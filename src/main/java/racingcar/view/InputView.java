package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String CAR_NAME_REQUEST_MSG = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRY_ROUND_REQUEST = "시도할 회수는 몇회인가요?";

    public String getCarNames() {
        System.out.println(CAR_NAME_REQUEST_MSG);
        return Console.readLine();
    }

    public String getTryRound() {
        System.out.println(TRY_ROUND_REQUEST);
        return Console.readLine();
    }

    public void closeConsole() {
        Console.close();
    }
}
