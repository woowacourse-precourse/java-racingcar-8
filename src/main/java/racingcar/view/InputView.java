package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    public Integer readAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String attempts = Console.readLine();
        try {
            return Integer.parseInt(attempts);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수가 Integer 타입이어야 합니다.");
        }
    }
}
