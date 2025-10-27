package racingcar.consoleIO;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String CAR_NAME_GUIDE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String RACE_COUNT_GUIDE = "시도할 횟수는 몇 회인가요?";

    public static String inputCarNames() {
        System.out.println(CAR_NAME_GUIDE);
        return Console.readLine();
    }

    public static String inputRaceCount() {
        System.out.println(RACE_COUNT_GUIDE);
        return Console.readLine();
    }
}
