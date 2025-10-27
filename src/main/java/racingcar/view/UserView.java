package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.common.InputValidation;

import java.util.List;

public class UserView {

    public List<String> inputCar() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        return InputValidation.carValid(input);
    }

    public int inputTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return InputValidation.tryCountValid(input);
    }
}
