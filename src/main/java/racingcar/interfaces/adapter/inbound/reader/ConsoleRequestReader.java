package racingcar.interfaces.adapter.inbound.reader;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleRequestReader implements RequestReader {
    @Override
    public String prompt() {
        return Console.readLine();
    }
}
