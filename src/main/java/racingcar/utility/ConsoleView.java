package racingcar.utility;

import camp.nextstep.edu.missionutils.Console;

public final class ConsoleView {

    public static String promptCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }
}
