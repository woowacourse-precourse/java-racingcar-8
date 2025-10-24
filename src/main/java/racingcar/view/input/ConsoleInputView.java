package racingcar.view.input;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.IntParser;

public class ConsoleInputView {

    public String readCarNames() {
        return Console.readLine();
    }

    public int readRaceRound() {
        String round = Console.readLine();
        return IntParser.parse(round);
    }
}
