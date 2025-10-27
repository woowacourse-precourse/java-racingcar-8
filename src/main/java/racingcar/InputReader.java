package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class InputReader {
    public static String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNames = Console.readLine();
        InputValidator.validateCarNames(carNames);
        return carNames;
    }

    public static String readTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String tryCount = Console.readLine();
        InputValidator.validateTryCount(tryCount);
        return tryCount;
    }
}
