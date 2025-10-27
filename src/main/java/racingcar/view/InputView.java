package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.Validator;

public class InputView {

    public static String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        Validator.validateCarNamesInput(input); // 입력값 자체에 대한 검증
        return input;
    }

    public static String readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        Validator.validateAttemptCount(input); // 입력값 자체에 대한 검증
        return input;
    }
}