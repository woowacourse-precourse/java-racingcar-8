package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Delimiter;

public class ConsoleInput {

    private final Delimiter delimiter;

    public ConsoleInput(Delimiter delimiter) {
        this.delimiter = delimiter;
    }

    public String getCarNamesInput() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 " +
                delimiter.getDescription() + " 기준으로 구분)");
        return Console.readLine();
    }

    public String getTryCountInput() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }

}