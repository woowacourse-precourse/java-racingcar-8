package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    // 자동차 이름 입력을 요청하고 입력값 반환함
    public String readCarNames() {
        System.out.println("경주할 자동차 이름(이름은 쉼표(,) 기준으로 구분");
        return Console.readLine();
    }

    // 시도할 횟수 입력을 요청하고 입력값 반환함
    public String readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }
}