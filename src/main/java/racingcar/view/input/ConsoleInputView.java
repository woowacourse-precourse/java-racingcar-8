package racingcar.view.input;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.IntParser;

public class ConsoleInputView {

    public String readCarNames() {
        return Console.readLine();
    }

    public int readMaxRound() {
        String maxRound = Console.readLine();
        return IntParser.parse(maxRound);
    }

    public void closeConsole() {
        Console.close();
    }
}
