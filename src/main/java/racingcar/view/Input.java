package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class Input {
    private static final String MSG_CARS_NAME = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String MSG_TRY_NUMS = "시도할 횟수는 몇 회 인가요?";

    private Input() {}

    public static String readCarNames() {
        System.out.println(MSG_CARS_NAME);
        return Console.readLine();
    }

    public static String readTryNums() {
        System.out.println(MSG_TRY_NUMS);
        return Console.readLine();
    }
}
