package racingcar.io.input;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleIO {

    public String promptLine(String message) {
        System.out.println(message);
        return Console.readLine();
    }

    public void println(String s) {
        System.out.println(s);
    }
}
