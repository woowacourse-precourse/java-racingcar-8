package racingcar.io;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleIO implements IOAdaptor {

    @Override
    public String promptLine(String message) {
        System.out.println(message);
        return Console.readLine();
    }

    @Override
    public void println(String s) {
        System.out.println(s);
    }
}
