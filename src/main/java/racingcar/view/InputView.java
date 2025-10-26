package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.validator.CarNameValidator;
import racingcar.validator.NumberValidator;

public class InputView {
    public String getCarName() {
        CarNameValidator carNameValidator = new CarNameValidator();

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return carNameValidator.validate(getInput());
    }

    public int getTryCount() {
        NumberValidator numberValidator = new NumberValidator();

        System.out.println("시도할 횟수는 몇 회인가요?");
        return numberValidator.validate(getInput());
    }

    private String getInput() {
        return Console.readLine();
    }
}
