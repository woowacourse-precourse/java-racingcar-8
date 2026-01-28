package racingcar.View;

import java.util.Arrays;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class InputView {

    public String[] getRacingCarsName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = readLine();
        return input.split(",");
    }

    public int getTrtCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        try {
            return Integer.parseInt(readLine());
        }
        catch (NumberFormatException exception) {
            throw new IllegalArgumentException();
        }
    }
}
