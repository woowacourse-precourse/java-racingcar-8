package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public String readInput(String promptString) {
        System.out.println(promptString);
        return Console.readLine();
    }
}
