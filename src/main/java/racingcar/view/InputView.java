package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.InputHandler;

import java.util.List;

public class InputView {
    public List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        List<String> names = InputHandler.splitByComma(line);
        InputHandler.validateNames(names);
        return names;
    }

    public int readTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = Console.readLine();
        int count = InputHandler.parsePositiveInt(line);
        if (count <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        return count;
    }

}
