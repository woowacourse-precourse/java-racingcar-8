package racingcar.adapter;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleInputHandler {
    private static final String carsInputPrompt = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String tryNumberInputPrompt = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";

    public String readCarsNameInput() {
        System.out.println(carsInputPrompt);
        return Console.readLine();
    }

    public String readTryNumberInput() {
        System.out.println(tryNumberInputPrompt);
        return Console.readLine();
    }
}
