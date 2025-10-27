package racingcar.input;

import camp.nextstep.edu.missionutils.Console;

/**
 * 콘솔 입력 구현체
 */
public class ConsoleReader implements Reader{

    @Override
    public String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    @Override
    public String readRound() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }
}